package com.example.ian_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here
        //create variables for the views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescTxt : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImgView : ImageView = findViewById(R.id.product_photo)

        //retrieve product infiormation from rthe intent
        val productName = intent.getStringExtra("product_name")
        val productCost = intent.getIntExtra("product_cost", 0)
        val productDescription = intent.getStringExtra("product_description")
        val productImg = intent.getStringExtra("product_image")

        val imgUrl = "https://kmuturi.alwaysdata.net/static/images/$productImg"

        //put product info in the corresponding view
        productNameTxt.text = productName
        productCostTxt.text = "Ksh $productCost"
        productDescTxt.text = productDescription

        //use glide to load the image from url above
        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)
        //end of product image
        //handle pay now

        val phoneEditText : EditText = findViewById(R.id.phoneTxt)
        val payBtn : Button = findViewById(R.id.payBtn)

        //on click listener for paybtn
        payBtn.setOnClickListener {
            //create the data container to send to server
            val data = RequestParams()

            //retrieve the data from the view
            val phone = phoneEditText.text.toString()

            if (phone.length !=12){
                Toast.makeText(applicationContext, "Enter a valid Number", Toast.LENGTH_SHORT)
            } else{
                //put phone and amount at data container
                val api ="https://kmuturi.alwaysdata.net/api/make_payment"

                //get the helper to send data to the api
                val helper = ApiHelper(applicationContext)
                helper.post(api, data)
            }
        }

    }
}