package com.example.projectl;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ImageView imageView;
    Button btnAdd;
    ArrayList<String> items;
    ArrayAdapter<String> adapter;
    HashMap<String, Integer> imageMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        imageView = findViewById(R.id.imageView);
        btnAdd = findViewById(R.id.btnAdd);

        items = new ArrayList<>();
        items.add("Rhino");
        items.add("Panther");
        items.add("Jaguar");
        items.add("Flamingo");

        imageMap.put("rhino", R.drawable.rhino);
        imageMap.put("panther", R.drawable.panther);
        imageMap.put("jaguar", R.drawable.jaguar);
        imageMap.put("flamingo", R.drawable.flamingo);
        imageMap.put("toucan", R.drawable.toucan);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selected = items.get(position).toLowerCase();
            if (imageMap.containsKey(selected)) {
                imageView.setImageResource(imageMap.get(selected));
            } else {
                imageView.setImageDrawable(null);
            }
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            String selected = items.get(position);
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Delete Item")
                    .setMessage("Do you want to delete " + selected + "?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        items.remove(position);
                        adapter.notifyDataSetChanged();
                        imageView.setImageDrawable(null);
                    })
                    .setNegativeButton("No", null)
                    .show();
            return true;
        });

        btnAdd.setOnClickListener(v -> showAddDialog());
    }

    private void showAddDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_add_item);

        EditText editName = dialog.findViewById(R.id.editName);
        TextView txtInfo = dialog.findViewById(R.id.txtInfo);
        Button btnSave = dialog.findViewById(R.id.btnSave);
        Button btnCancel = dialog.findViewById(R.id.btnCancel);

        txtInfo.setText("If you want a pic for the item it needs to be Toucan");

        btnSave.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            if (!name.isEmpty()) {
                items.add(name);
                adapter.notifyDataSetChanged();
                dialog.dismiss();
            } else {
                editName.setError("Enter a name");
            }
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }
}
