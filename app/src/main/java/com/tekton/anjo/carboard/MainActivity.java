package com.tekton.anjo.carboard;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.StrictMode;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.view.View;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.trilead.ssh2.Connection;
import com.trilead.ssh2.Session;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class MainActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private Connection connection;
    private Session session;
    // declare the dialog as a member field of your activity
    ProgressDialog mProgressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
                Toast.makeText(MainActivity.this, "This is my Toast message!",
                        Toast.LENGTH_LONG).show();
            }
        });

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.setDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);


        // instantiate it within the onCreate method
        mProgressDialog = new ProgressDialog(MainActivity.this);
        mProgressDialog.setMessage("A message");
        mProgressDialog.setIndeterminate(true);
        mProgressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        mProgressDialog.setCancelable(true);


        //Buttons
        /**
        Button startButton = (Button) findViewById(R.id.start_button);
        startButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                int SDK_INT = android.os.Build.VERSION.SDK_INT;
                if (SDK_INT > 8) {
                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                            .permitAll().build();
                    StrictMode.setThreadPolicy(policy);

                    try {
                        connection = new Connection("anjosantos", 22);
                        connection.connect();
                        boolean auth = connection.authenticateWithPassword("pi", "anjoanjo");
                        if (!auth) {

                        }
                        session = connection.openSession();
                        session.execCommand("sh /etc/init.d/start_seamless_video.sh");
                        Thread.sleep(2000);
                        session.getStdin().close(); // nothing to write here
                        session.getStderr().close();

                    } catch (IOException e) {
                        e.printStackTrace();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    } finally {
                        connection.close();
                    }

                }

            }
        });

        Button stopButton = (Button) findViewById(R.id.stop_button);
        stopButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                int SDK_INT = android.os.Build.VERSION.SDK_INT;
                if (SDK_INT > 8) {
                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                            .permitAll().build();
                    StrictMode.setThreadPolicy(policy);

                    try {
                        connection = new Connection("anjosantos", 22);
                        connection.connect();
                        boolean auth = connection.authenticateWithPassword("pi", "anjoanjo");
                        if (!auth) {

                        }
                        session = connection.openSession();
                        session.execCommand("sh /etc/init.d/stop_seamless_video.sh");
                        session.getStdin().close(); // nothing to write here
                        session.getStderr().close();

                    } catch (IOException e) {
                        e.printStackTrace();
                    } finally {
                        connection.close();
                    }

                }
            }
        });*/

        Button connectButton = (Button) findViewById(R.id.connect_button);
        connectButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                int SDK_INT = android.os.Build.VERSION.SDK_INT;
                if (SDK_INT > 8) {
                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                            .permitAll().build();
                    StrictMode.setThreadPolicy(policy);

                    try {

                        //connection = new Connection("172.24.1.1", 22);
                        connection = new Connection("anjosantos", 22);

                        connection.connect();
                        boolean auth = connection.authenticateWithPassword("pi", "anjoanjo");
                        if (auth) {
                            Toast.makeText(MainActivity.this, "Connected!",
                                    Toast.LENGTH_LONG).show();
                        }



                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                }
            }
        });

        Button disconnectButton = (Button) findViewById(R.id.disconnect_button);
        disconnectButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                int SDK_INT = android.os.Build.VERSION.SDK_INT;
                if (SDK_INT > 8) {
                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                            .permitAll().build();
                    StrictMode.setThreadPolicy(policy);

                    try {

                        session.getStdin().close(); // nothing to write here
                        session.getStderr().close();
                        connection.close();


                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                }
            }
        });

        Button playButton = (Button) findViewById(R.id.play_button);
        playButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                int SDK_INT = android.os.Build.VERSION.SDK_INT;
                if (SDK_INT > 8) {
                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                            .permitAll().build();
                    StrictMode.setThreadPolicy(policy);

                    try {
                        session = connection.openSession();
                        session.execCommand("sh /etc/init.d/start_seamless_video.sh");
                    } catch (IOException e) {
                        e.printStackTrace();
                    } finally {
                        //session.close();
                    }

                }
            }
        });
        Button stopButton = (Button) findViewById(R.id.stop_button);
        stopButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                int SDK_INT = android.os.Build.VERSION.SDK_INT;
                if (SDK_INT > 8) {
                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                            .permitAll().build();
                    StrictMode.setThreadPolicy(policy);

                    try {
                        session = connection.openSession();
                        session.execCommand("sh /etc/init.d/stop_seamless_video.sh");
                    } catch (IOException e) {
                        e.printStackTrace();
                    } finally {
                        session.close();
                    }

                }
            }
        });
        final EditText editText = (EditText) findViewById(R.id.filename);
        Button transferButton = (Button) findViewById(R.id.transfer_button);
        transferButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                int SDK_INT = android.os.Build.VERSION.SDK_INT;
                if (SDK_INT > 8) {
                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                            .permitAll().build();
                    StrictMode.setThreadPolicy(policy);

                    String SFTPHOST = "anjosantos";
                    int SFTPPORT = 22;
                    String SFTPUSER = "pi";
                    String SFTPPASS = "anjoanjo";
                    String SFTPWORKINGDIR = "/video/";
                    String FILETOTRANSFER = "/storage/emulated/0/carboard/"+editText.getText()+".h264";

                    com.jcraft.jsch.Session session = null;
                    Channel channel = null;
                    ChannelSftp channelSftp = null;

                    try {
                        JSch jsch = new JSch();
                        session = jsch.getSession(SFTPUSER, SFTPHOST, SFTPPORT);
                        session.setPassword(SFTPPASS);
                        java.util.Properties config = new java.util.Properties();
                        config.put("StrictHostKeyChecking", "no");
                        session.setConfig(config);
                        session.connect();
                        channel = session.openChannel("sftp");
                        channel.connect();
                        channelSftp = (ChannelSftp) channel;
                        channelSftp.cd(SFTPWORKINGDIR);
                        File f = new File(FILETOTRANSFER);
                        channelSftp.put(new FileInputStream(f), f.getName());
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
                InputMethodManager inputManager = (InputMethodManager)
                        getSystemService(Context.INPUT_METHOD_SERVICE);

                inputManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(),
                        InputMethodManager.HIDE_NOT_ALWAYS);

                editText.setText("");
            }
        });
        Button writeButton = (Button) findViewById(R.id.write_button);
        writeButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                int SDK_INT = android.os.Build.VERSION.SDK_INT;
                if (SDK_INT > 8) {
                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                            .permitAll().build();
                    StrictMode.setThreadPolicy(policy);
                    String str_Content = "Write this content to linux file";

                    int int_SSHPort = 22; //By default SSH port of linux system is 22. Please check yours if it is different.
                    String str_Directory = "/video/";
                    String str_Host = "anjosantos";
                    String str_Username = "pi";
                    String str_Password = "anjoanjo";
                    String str_File = "file_to_write.txt";
                    WriteFileToLinux(str_Host, str_Username, str_Password, int_SSHPort, str_Content, str_Directory, str_File);
                }
            }
        });
        Button downloadButton = (Button) findViewById(R.id.download_button);
        downloadButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                // execute this when the downloader must be fired
                final DownloadTask downloadTask = new DownloadTask(MainActivity.this, mProgressDialog);
                downloadTask.execute("https://volafile.org/get/dpDxvVnn2ABp/4.h264");

                mProgressDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
                    @Override
                    public void onCancel(DialogInterface dialog) {
                        downloadTask.cancel(true);
                    }
                });
            }
        });

    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.nav_camera) {
            // Handle the camera action
        } else if (id == R.id.nav_gallery) {

        } else if (id == R.id.nav_slideshow) {

        } else if (id == R.id.nav_manage) {

        } else if (id == R.id.nav_share) {

        } else if (id == R.id.nav_send) {

        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    public void WriteFileToLinux(String str_Host, String str_Username, String str_Password, int int_Port, String str_Content, String str_FileDirectory, String str_FileName)
    {
        JSch obj_JSch = new JSch();
        com.jcraft.jsch.Session obj_Session = null;
        try
        {
            obj_Session = obj_JSch.getSession(str_Username, str_Host);
            obj_Session.setPort(int_Port);
            obj_Session.setPassword(str_Password);
            Properties obj_Properties = new Properties();
            obj_Properties.put("StrictHostKeyChecking", "no");
            obj_Session.setConfig(obj_Properties);
            obj_Session.connect();
            Channel obj_Channel = obj_Session.openChannel("sftp");
            obj_Channel.connect();
            ChannelSftp obj_SFTPChannel = (ChannelSftp) obj_Channel;
            obj_SFTPChannel.cd(str_FileDirectory);
            InputStream obj_InputStream = new ByteArrayInputStream(str_Content.getBytes());
            obj_SFTPChannel.put(obj_InputStream, str_FileDirectory + str_FileName );
            obj_SFTPChannel.exit();
            obj_InputStream.close();
            obj_Channel.disconnect();
            obj_Session.disconnect();
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }
}
