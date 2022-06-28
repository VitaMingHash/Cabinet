package com.cannan.cabinet.camera;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;

public class MyActivityBase extends FragmentActivity {
    public static void instance(Context context, Class<?> cType, Bundle args){
        Intent intent = new Intent(context, cType);
        if(args !=null){
            intent.putExtras(args);
        }
        context.startActivity(intent);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}
