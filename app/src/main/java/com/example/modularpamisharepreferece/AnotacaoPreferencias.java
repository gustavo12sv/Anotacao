package com.example.modularpamisharepreferece;

import android.content.Context;
import android.content.SharedPreferences;

public class AnotacaoPreferencias {
    public final SharedPreferences preferences;
    public final SharedPreferences.Editor editor;
    public AnotacaoPreferencias(Context contexto){
        preferences = contexto.getSharedPreferences("arquivo preferencias", Context.MODE_PRIVATE);
        editor = preferences.edit();
    }
            public void salvarAnotacao(String anotacao){
            }
    public String recuperarAnotacao(){

                return "";

    }

}
