package com.example.androidmaster.heroapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidmaster.R
import com.example.androidmaster.databinding.ActivityHeroListBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.content.Intent
import com.example.androidmaster.heroapp.DetailHeroActivity.Companion.EXTRA_ID

class HeroListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHeroListBinding //view Binding
    private lateinit var retrofit: Retrofit

    private lateinit var adapter: SuperheroAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHeroListBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        retrofit = getRetrofit()
        initUI()

    }

    private fun initUI() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                searchByName(query.orEmpty())
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean { return false }
        })

        adapter = SuperheroAdapter{ superheroId -> navigateToDetail(superheroId) }
        binding.rvHero.setHasFixedSize(true)
        binding.rvHero.layoutManager = LinearLayoutManager(this)
        binding.rvHero.adapter = adapter
    }

    private fun searchByName(query: String) {
        binding.progressBar.isVisible = true
        CoroutineScope(Dispatchers.IO).launch {
            val myResponse: Response<HeroDataResponse> = retrofit.create(ApiService::class.java).getHeroes(query)
            if(myResponse.isSuccessful){
                Log.i("Ray", "Funciona")
                val response: HeroDataResponse? = myResponse.body()
                if(response != null){
                    Log.i("Ray", response.toString())
                    runOnUiThread {
                        adapter.updateList(response.heroes)
                        binding.progressBar.isVisible = false
                    }
                }
            }else{
                Log.i("Ray", "No funciona")
            }
        }
    }

    private fun getRetrofit(): Retrofit {
        //Objeto retrofit
        return Retrofit
            .Builder()
            .baseUrl("https://superheroapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private fun navigateToDetail(id:String){
        val intent = Intent(this, DetailHeroActivity::class.java)
        intent.putExtra(EXTRA_ID, id)
        startActivity(intent)
    }



}