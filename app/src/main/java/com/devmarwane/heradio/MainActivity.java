package com.devmarwane.heradio;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.nfc.Tag;
import android.os.RecoverySystem;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.support.v7.widget.ToolbarWidgetWrapper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;
import java.lang.reflect.Field;

import static com.devmarwane.heradio.R.id.btnradio2m;

public class MainActivity extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);





    }
    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
                .setTitle("Really Exit?")
                .setMessage("Are you sure you want to exit?")
                .setNegativeButton(android.R.string.no, null)
                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {

                    public void onClick(DialogInterface arg0, int arg1) {
                        MainActivity.super.onBackPressed();
                        mp.stop();
                        mp.reset();
                        finish();
                    }
                }).create().show();
    }
    String Stream_Url;
    final MediaPlayer mp = new MediaPlayer();


    private void PlayStream (String url)
    {
        if (!cnxtest()){
            Toast.makeText(this, " Veuillez vérifier votre connexion internet et réessayer", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            final ProgressDialog pds = new ProgressDialog(MainActivity.this);
            pds.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            pds.setMessage("Radio en fonctionnement");
            pds.setIndeterminate(false);
            pds.setCancelable(true);
            pds.show();


            mp.reset();
            mp.setDataSource(url);
            mp.prepareAsync();
            mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    mp.start();
                    pds.dismiss();
                }
            });

        }
        catch (IOException e)
        {

        }
    }
    public void buttonPress(View v) {
        String ttt =getResources().getResourceEntryName(v.getId());
        String id=ttt.substring(3);
        try
        {
            int r = getApplicationContext().getResources().getIdentifier(id, "string", this.getPackageName());
            String s = getResources().getString(r);
            PlayStream(s);
        }
        catch (Exception e){
            Toast.makeText(this, "Une erreur est survenue à partir de la source", Toast.LENGTH_SHORT).show();
        }
    }

    public boolean cnxtest()
    {
        ConnectivityManager cm =(ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null && activeNetwork.isConnectedOrConnecting();
        return isConnected;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id=item.getItemId();
        if (id==R.id.btnStop)
        {
            mp.stop();
        }

        return super.onOptionsItemSelected(item);
    }

}
