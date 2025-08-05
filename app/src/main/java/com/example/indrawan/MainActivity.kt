package com.example.indrawan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var dbhelper:UserDatabaseHelper

    private lateinit var user: EditText
    private lateinit var password: EditText
    private lateinit var login: Button
    private lateinit var usr: String
    private lateinit var pwd: String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


      dbhelper = UserDatabaseHelper(this)


        user= findViewById(R.id.username)
        password= findViewById(R.id.password)
        login= findViewById(R.id.masuk)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        login.setOnClickListener(){
            usr=user.text.toString()
            pwd=password.text.toString()


            if (usr.isEmpty() || pwd.isEmpty()){
                Toast.makeText(applicationContext,"Login Berhasil", Toast.LENGTH_SHORT) .show(
                )
                return@setOnClickListener


                startActivity(Intent(this@MainActivity,home::class.java))
                finish()

            }
            val isValid = dbhelper.checkuser(usr,pwd)
            if(isValid) {
                Toast.makeText(applicationContext, "login berhassil", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@MainActivity, home::class.java))
                finish()
                intent.putExtra("username",usr)
                startActivity(intent)
            }
            else {
                AlertDialog.Builder(this).apply {
                    setCancelable(false)
                    setMessage("username atau password salah !")
                    setPositiveButton("Keluar") { _, _ ->
                        finishAndRemoveTask()
                        Toast.makeText(applicationContext, "Ulah Kapok", Toast.LENGTH_SHORT).show()
                    }
                    setNegativeButton("Ulangi") { dialog, _ ->
                        dialog.cancel()
                    }
                    create()
                    show()
                }
            }

            }
        }
    }



