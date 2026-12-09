package com.taskpulse.app;
import android.app.job.*;
public class UpdateJob extends JobService {
public boolean onStartJob(JobParameters p){new Thread(()->{try{int code=Updates.latest();if(code>Updates.current(this)&&getSharedPreferences("updates",0).getInt("notified",0)!=code){Updates.notifyAvailable(this,code);getSharedPreferences("updates",0).edit().putInt("notified",code).apply();}}catch(Exception ignored){}jobFinished(p,false);}).start();return true;}
public boolean onStopJob(JobParameters p){return true;}
}