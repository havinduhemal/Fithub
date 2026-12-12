package com.s92069040.fithub;

import static android.widget.Toast.makeText;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import com.google.android.material.textfield.TextInputEditText;

import java.util.HashMap;
import java.util.Map;

public class SignUp extends AppCompatActivity {


        EditText username,password,repassword;
        Button register;

    TextView alreadyHaveAccount;
        DBHelper DB;
    

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        username = findViewById(R.id.registerUsername);
        password = findViewById(R.id.registerPassword);
        repassword = findViewById(R.id.registerRePassword);
        register = findViewById(R.id.registerBtn);
        alreadyHaveAccount = findViewById(R.id.alreadyHaveAccount);
        DB= new DBHelper(this);

        register.setOnClickListener(new  View.OnClickListener() {

            @Override
            public void onClick(View v) {
                String user= username.getText().toString();
                String pass= password.getText().toString();
                String repass= repassword.getText().toString();

                if (TextUtils.isEmpty(user) || TextUtils.isEmpty(pass) || TextUtils.isEmpty(repass))
                    Toast.makeText(SignUp.this,"All fields Required",Toast.LENGTH_SHORT).show();
                else {
                    if (pass.equals(repass)) {
                        Boolean checkuser = DB.checkusername(user);
                        if (checkuser==false){
                            Boolean insert = DB.insertData(user,pass);
                        if(insert==true){
                            Toast.makeText(SignUp.this, "Registerd Successfully" ,Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(getApplicationContext(),Login.class);
                            startActivity(intent);
                        }else{
                            Toast.makeText(SignUp.this, "Registration faild", Toast.LENGTH_SHORT).show();
                        }

                        }
                        else {
                            Toast.makeText(SignUp.this, "User already Exists", Toast.LENGTH_SHORT).show();

                        }
                    }else {
                        Toast.makeText(SignUp.this,"Passwords are not matching",Toast.LENGTH_SHORT).show();
                    }
                }



            }
        });

        alreadyHaveAccount.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getApplicationContext(),Login.class);
                startActivity(intent);

            }
        });


    }

}











