package progark.mygdx.game.android;

import static android.content.ContentValues.TAG;

import android.util.Log;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;
import java.util.Map;

import progark.mygdx.game.DataHolderClass;
import progark.mygdx.game.FirebaseInterface;

public class AndroidInterfaceClass implements FirebaseInterface {
    FirebaseDatabase database;
    DatabaseReference myRef;

    public AndroidInterfaceClass()
    {
        database = FirebaseDatabase.getInstance("https://colormystery-ac885-default-rtdb.europe-west1.firebasedatabase.app");
        myRef = database.getReference("message");
    }

    @Override
    public void createGame(String nickname, String pin, String mode, String level, String player) {
        DatabaseReference lobbyReference = database.getReference("lobby").child(pin);

        Map<String, Object> newGamedata = new HashMap<>();
        newGamedata.put("pin", pin);
        newGamedata.put("hostNickname", nickname);
        newGamedata.put("gameStarted", false);
        newGamedata.put("mode", mode);   // You had "level" here but should store mode separately
        newGamedata.put("level", level);
        newGamedata.put("playerType", player); // Store player mode: single/multi

        lobbyReference.setValue(newGamedata)
            .addOnSuccessListener(aVoid -> {
                Log.d("FIREBASE", "Game created successfully!");
            })
            .addOnFailureListener(e -> {
                Log.e("FIREBASE", "Failed to create game", e);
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
}
