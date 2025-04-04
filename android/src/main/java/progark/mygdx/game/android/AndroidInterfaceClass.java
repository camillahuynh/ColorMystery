package progark.mygdx.game.android;

import static android.content.ContentValues.TAG;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import progark.mygdx.game.DataHolderClass;
import progark.mygdx.game.FirebaseInterface;
import progark.mygdx.game.model.Game;
import progark.mygdx.game.model.Player;

public class AndroidInterfaceClass implements FirebaseInterface {
    FirebaseDatabase database;
    DatabaseReference myRef;

    public AndroidInterfaceClass()
    {
        database = FirebaseDatabase.getInstance("https://colormystery-ac885-default-rtdb.europe-west1.firebasedatabase.app");
        myRef = database.getReference("message");
    }

    @Override
    public void createGame(String pin, Game game) {
        DatabaseReference gameRef = database.getReference("games").child(pin);
        Map<String, Object> gameData = new HashMap<>();
        gameData.put("pin", pin);
        gameData.put("mode", game.getMode().getMode());
        gameData.put("numColors", game.getMode().getNumColors());
        gameData.put("numPegs", game.getMode().getNumPegs());
        gameData.put("availableColors", game.getAvailableColors());
        if (!game.getPlayers().isEmpty()) {
            Player host = game.getPlayers().get(0);
            Map<String, Object> hostData = new HashMap<>();
            hostData.put("name", host.getName());
            hostData.put("score", host.getScore());
            hostData.put("isColorblind", host.getIsColorblind());
            gameData.put("host", hostData);
        }
        // Store secret code as list of peg colors (if needed)
        //gameData.put("secretCode", game.getSecretCode());

        gameRef.setValue(gameData)
            .addOnSuccessListener(aVoid -> {
                Log.d("FIREBASE", "Game model saved successfully.");
            })
            .addOnFailureListener(e -> {
                Log.e("FIREBASE", "Failed to save game model", e);
            });
    }

    @Override
    public void joinLobby(String pin, Player player, Runnable onSuccess, Runnable onFail) {
        DatabaseReference gameRef = database.getReference("games").child(pin);
        gameRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                Map<String, Object> gameData = (Map<String, Object>) dataSnapshot.getValue();
                if (gameData != null) {
                    Map<String, Object> players = (Map<String, Object>) gameData.get("players");
                    if (players == null) {
                        players = new HashMap<>(); // initialize if it doesn't exist
                    }

                    // Add the new player
                    Map<String, Object> playerData = new HashMap<>();
                    playerData.put("score", 0);
                    playerData.put("finished", false);
                    playerData.put("name", player.getName());
                    playerData.put("isColorblind", false); // or true if needed

                    players.put(player.getName(), playerData);
                    gameData.put("players", players);

                    gameRef.setValue(gameData).addOnSuccessListener(aVoid -> {
                        System.out.println(player.getName() + " joined the lobby with PIN: " + pin);
                        onSuccess.run();
                    }).addOnFailureListener(e -> {
                        System.err.println("Failed to join lobby: " + e.getMessage());
                        onFail.run();
                    });
                } else {
                    System.err.println("Error: Lobby with PIN " + pin + " does not exist.");
                    onFail.run();
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                System.err.println("Error joining lobby: " + databaseError.getMessage());
                onFail.run();
            }
        });
    }


    @Override
    public void SomeFunction() {
        System.out.println("Just some function");

    }

    @Override
    public void FirstFireBaseTest() {
        if(myRef != null){
            myRef.setValue("Sindy");
        }
        else{
            System.out.println("Databasereference was not set -> therefore could not write to DB");
        }
    }

    @Override
    public void SetOnValueChangedListener(final DataHolderClass dataholder) {
        myRef.addValueEventListener(new ValueEventListener() {
            // Read from the database

            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                String value = dataSnapshot.getValue(String.class);
                Log.d(TAG, "Value is: " + value);
                dataholder.someValue = value;
                dataholder.PrintSomeValue();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.w(TAG, "Failed to read value.", error.toException());
            }
        });
    }

    @Override
    public void SetValueInDb(String target, String value) {
        myRef = database.getReference(target);
        myRef.setValue(value);
    }

    @Override
    public void listenForPlayers(String pin, PlayerUpdateListener listener) {
        myRef = database.getReference("games").child(pin).child("players");
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                List<String> playerNames = new ArrayList<>();
                for (DataSnapshot playerSnapshot : dataSnapshot.getChildren()) {
                    String playerName = playerSnapshot.child("name").getValue(String.class);
                    if (playerName != null) {
                        playerNames.add(playerName);
                    }
                }
                listener.onPlayersUpdated(playerNames); // Notify UI that players list changed
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Log.e("FIREBASE", "Failed to listen for players", databaseError.toException());
            }
        });
    }
}
