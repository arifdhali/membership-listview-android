    package com.example.membership;

    import android.os.Bundle;
    import android.view.View;
    import android.widget.ArrayAdapter;
    import android.widget.Button;
    import android.widget.EditText;
    import android.widget.ListView;
    import android.widget.Spinner;
    import android.widget.Toast;

    import androidx.activity.EdgeToEdge;
    import androidx.appcompat.app.AppCompatActivity;
    import androidx.core.graphics.Insets;
    import androidx.core.view.ViewCompat;
    import androidx.core.view.WindowInsetsCompat;

    import java.util.ArrayDeque;
    import java.util.ArrayList;
    import java.util.List;

    public class MainActivity extends AppCompatActivity {
        EditText Mname, Mid, Mcontact;
        Spinner Mtype;

        Button MRegister, Mdelete;
        ListView listView;

        ArrayList<String> memberList;
        ArrayAdapter<CharSequence> spinnerAdapter;
        ArrayAdapter<String> ListAdapter;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_main);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(40, systemBars.top, 40, systemBars.bottom);
                return insets;
            });
            init();
        }


        private void init() {
            Mname = findViewById(R.id.mName);
            Mid = findViewById(R.id.mID);
            Mcontact = findViewById(R.id.mContact);

            Mtype = findViewById(R.id.mType);

            MRegister = findViewById(R.id.mRegister);
            Mdelete = findViewById(R.id.mDelete);
            listView = findViewById(R.id.mList);


            spinnerAdapter = ArrayAdapter.createFromResource(this, R.array.plan_types, android.R.layout.simple_spinner_item);
            spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

            Mtype.setAdapter(spinnerAdapter);


            memberList = new ArrayList<>();
            ListAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_multiple_choice, memberList);
            listView.setAdapter(ListAdapter);

            MRegister.setOnClickListener(v -> handleRegisterMember());
            Mdelete.setOnClickListener(v -> handleDeleteMember());
            listView.setOnItemClickListener((parent, view, position, id) -> updateDeleteButton());


        }

        private void handleRegisterMember() {
            String name = Mname.getText().toString().trim();
            String id = Mid.getText().toString().trim();
            String contact = Mcontact.getText().toString().trim();
            String plan_type = Mtype.getSelectedItem().toString();
            String memDetails = "ID: " + id +
                    "\nName: " + name +
                    "\nPlan: " + plan_type +
                    "\nContact: " + contact;

            memberList.add(memDetails);
            ListAdapter.notifyDataSetChanged();
            listView.clearChoices();

            Mname.setText("");
            Mid.setText("");
            Mcontact.setText("");
        }


        private void handleDeleteMember() {
            for (int i = listView.getCount() - 1; i >= 0; i--) {
                if (listView.isItemChecked(i)) {
                    memberList.remove(i);
                }
            }
            Toast.makeText(this,"Item deleted successfully",Toast.LENGTH_SHORT).show();
            ListAdapter.notifyDataSetChanged();
            listView.clearChoices();
            updateDeleteButton();
        }

        private void updateDeleteButton() {

            int count = listView.getCheckedItemCount();

            if (count > 0) {
                Mdelete.setVisibility(View.VISIBLE);
                Mdelete.setText(getResources().getQuantityString(R.plurals.delete_items, count, count));

            } else {
                Mdelete.setVisibility(View.GONE);
            }


        }
    }