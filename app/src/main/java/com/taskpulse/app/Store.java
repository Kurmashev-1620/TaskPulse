package com.taskpulse.app;
import android.content.*; import android.app.*; import android.os.Build; import org.json.*;
final class Store {
static JSONArray all(Context c){try{return new JSONArray(c.getSharedPreferences("tasks",0).getString("data","[]"));}catch(Exception e){return new JSONArray();}}
static void save(Context c,JSONArray a){c.getSharedPreferences("tasks",0).edit().putString("data",a.toString()).commit();}
static JSONObject find(JSONArray a,int id){for(int i=0;i<a.length();i++){JSONObject t=a.optJSONObject(i);if(t!=null&&t.optInt("id")==id)return t;}return null;}
static PendingIntent alarm(Context c,int id){return PendingIntent.getBroadcast(c,id,new Intent(c,Reminder.class).setAction("alarm").putExtra("id",id),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
static void schedule(Context c,JSONObject t){if(t.optBoolean("done"))return; AlarmManager a=c.getSystemService(AlarmManager.class);long time=Math.max(System.currentTimeMillis()+1000,t.optLong("next"));PendingIntent p=alarm(c,t.optInt("id"));if(Build.VERSION.SDK_INT<31||a.canScheduleExactAlarms()){try{a.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,time,p);return;}catch(SecurityException ignored){}}a.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,time,p);}
static long first(long due){long now=System.currentTimeMillis();for(int min:new int[]{30,15,5,1,0}){long at=due-min*60000L;if(at>now)return at;}return now+1000;}
static long following(long due,long now,int interval){if(now>=due)return now+Math.max(1,interval)*60000L;return first(due);}
static void remove(Context c,int id){JSONArray old=all(c),a=new JSONArray();for(int i=0;i<old.length();i++){JSONObject t=old.optJSONObject(i);if(t!=null&&t.optInt("id")!=id)a.put(t);}save(c,a);c.getSystemService(AlarmManager.class).cancel(alarm(c,id));c.getSystemService(NotificationManager.class).cancel(id);}
static void snooze(Context c,int id,int minutes){JSONArray a=all(c);JSONObject t=find(a,id);if(t==null||t.optBoolean("done"))return;try{t.put("next",System.currentTimeMillis()+minutes*60000L);}catch(Exception e){return;}save(c,a);c.getSystemService(NotificationManager.class).cancel(id);schedule(c,t);}
static void change(Context c,int id,boolean done){JSONArray a=all(c);JSONObject t=find(a,id);if(t==null)return;try{t.put("done",done);if(!done)t.put("next",first(t.optLong("due")));}catch(Exception e){return;}save(c,a);c.getSystemService(NotificationManager.class).cancel(id);c.getSystemService(AlarmManager.class).cancel(alarm(c,id));if(!done)schedule(c,t);}
}