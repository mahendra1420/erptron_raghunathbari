package com.anada.marga.school.raghunathbari.android.firebase_services;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.anada.marga.school.raghunathbari.android.R;
import com.anada.marga.school.raghunathbari.android.activity.AttendanceActivity;
import com.anada.marga.school.raghunathbari.android.activity.NoticeActivity;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.ltsvm.android.util.ApplicationPrefs;

import java.util.Map;
import java.util.Objects;

public class MyFirebaseMessagingService extends FirebaseMessagingService {
    private static final String TAG = "MyFirebaseMsgService";
    private ApplicationPrefs prefs;
    boolean rate = true;

    @RequiresApi(api = Build.VERSION_CODES.S)
    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        String from = remoteMessage.getFrom();
        Map data = remoteMessage.getData();
        Log.e("Notification - 1", "onMessageReceived" + remoteMessage);
        Log.e("Notification - 1", "onMessageReceived" + data);
        Log.e("Notification - 2", "From: " + remoteMessage.getFrom());
//        generateNotification(remoteMessage.getData());
        if (remoteMessage.getData().size() > 0) {
            Log.d("Notification - 3", "Message data payload: " + remoteMessage.getData());
            if (/* Check if data needs to be processed by long running job */ true) {
                // For long-running tasks (10 seconds or more) use WorkManager.
                generateNotification(remoteMessage.getData());
                scheduleJob();
            } else {
                handleNow();
            }
        }
//        sendNotification(remoteMessage.getNotification().getTitle(), remoteMessage.getNotification().getBody(), null, null, null, null);
        // Check if message contains a notification payload.
        if (remoteMessage.getNotification() != null) {
            generateNotification(remoteMessage.getData());
            Log.e("Notification - 4", "Message Notification Body: " + remoteMessage.getNotification().getBody());
        }

        if (remoteMessage.getData().size() > 0) {
            Log.e("Notification - 5", "onMessageReceived: Data - " + remoteMessage.getData().toString());
            generateNotification(remoteMessage.getData());
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.S)
    private void generateNotification(Map<String, String> data) {
        /*Log.e("MyLogData", " noti"+ data.get("notification_for").toString());
        Log.e("MyLogData","data"+ data.containsKey("notification_for"));*/
        try {
            sendNotification(data.get("title"), data.get("message"), data.get("notification_for"), data.get("order_id"), null, null);
            if (data.containsKey("notification_for")) {
                if (Objects.requireNonNull(data.get("notification_for")).equalsIgnoreCase("Attendance")) {
                    if (data.containsKey("title") && data.containsKey("message")) {
                        String CHANNEL_ID = "my_channel_01";
                        CharSequence CHANNEL_NAME = "General";
                        String CHANNEL_DESCRIPTION = "General Notification";
                        createNotificationChannel(CHANNEL_ID, CHANNEL_NAME, CHANNEL_DESCRIPTION);
                        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(getApplicationContext());
                        Intent msgintent = new Intent("orderStatusUpdated");
                        localBroadcastManager.sendBroadcast(msgintent);
                        Intent intent = new Intent(this, AttendanceActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        sendNotification(data.get("title"), data.get("message"), data.get("notification_for"), data.get("order_id"), null, null);
                    }
                } else if (data.get("notification_for").equalsIgnoreCase("Notice")) {
                    if (data.containsKey("title") && data.containsKey("message")) {
                        String CHANNEL_ID = "my_channel_02";
                        CharSequence CHANNEL_NAME = "User";
                        String CHANNEL_DESCRIPTION = "User Accepted Notification";
                        createNotificationChannel(CHANNEL_ID, CHANNEL_NAME, CHANNEL_DESCRIPTION);
                        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(getApplicationContext());
                        Intent msgintent = new Intent("orderStatusUpdated");
                        localBroadcastManager.sendBroadcast(msgintent);
                        Intent intent = new Intent(this, NoticeActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        sendNotification(data.get("title"), data.get("message"), data.get("notification_for"), data.get("order_id"), null, null);
                    }
                } else if (data.get("type").equalsIgnoreCase("user_rejected_service")) {
                    if (data.containsKey("title") && data.containsKey("message")) {
                        String CHANNEL_ID = "my_channel_03";
                        CharSequence CHANNEL_NAME = "User";
                        String CHANNEL_DESCRIPTION = "User Rejested Notification";
                        createNotificationChannel(CHANNEL_ID, CHANNEL_NAME, CHANNEL_DESCRIPTION);
                        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(getApplicationContext());
                        Intent msgintent = new Intent("orderStatusUpdated");
                        localBroadcastManager.sendBroadcast(msgintent);
//                    Intent intent = new Intent(this, ProfessionerHomePageActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        sendNotification(data.get("title"), data.get("message"), data.get("notification_for"), data.get("order_id"), null, null);
                    }
                } else if (data.get("type").equalsIgnoreCase("professionar_request_service")) {
                    if (data.containsKey("title") && data.containsKey("message")) {
                        String CHANNEL_ID = "my_channel_04";
                        CharSequence CHANNEL_NAME = "Professionar";
                        String CHANNEL_DESCRIPTION = "Professionar Request Service Notification";
                        createNotificationChannel(CHANNEL_ID, CHANNEL_NAME, CHANNEL_DESCRIPTION);
                        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(getApplicationContext());
                        Intent msgintent = new Intent("orderStatusUpdated");
                        localBroadcastManager.sendBroadcast(msgintent);
//                    Intent intent = new Intent(this, ProfessionalListActivity.class);
                        intent.putExtra("orderId", data.get("order_id"));
                        Log.e("orderidsend", "" + data.get("order_id"));
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        sendNotification(data.get("title"), data.get("message"), data.get("notification_for"), data.get("order_id"), null, null);
                    }
                } else if (data.get("type").equalsIgnoreCase("professionar_rejected_service")) {
                    if (data.containsKey("title") && data.containsKey("message")) {
                        String CHANNEL_ID = "my_channel_05";
                        CharSequence CHANNEL_NAME = "Professionar";
                        String CHANNEL_DESCRIPTION = "Professionar Rejected Service Notification";
                        createNotificationChannel(CHANNEL_ID, CHANNEL_NAME, CHANNEL_DESCRIPTION);
                        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(getApplicationContext());
                        Intent msgintent = new Intent("orderStatusUpdated");
                        localBroadcastManager.sendBroadcast(msgintent);
//                    Intent intent = new Intent(this, ProfessionalListActivity.class);
                        intent.putExtra("orderId", data.get("order_id"));
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        sendNotification(data.get("title"), data.get("message"), data.get("notification_for"), data.get("order_id"), null, null);
                    }
                } else if (data.get("type").equalsIgnoreCase("professionar_completed_service")) {
                    if (data.containsKey("title") && data.containsKey("message")) {
                        String CHANNEL_ID = "my_channel_06";
                        CharSequence CHANNEL_NAME = "Professionar";
                        String CHANNEL_DESCRIPTION = "Professionar Compeletd Service Notification";
                        createNotificationChannel(CHANNEL_ID, CHANNEL_NAME, CHANNEL_DESCRIPTION);
                        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(getApplicationContext());
                        Intent msgintent = new Intent("orderStatusUpdated");
                        localBroadcastManager.sendBroadcast(msgintent);
//                    Intent intent = new Intent(this, ProfessionalListActivity.class);
                        intent.putExtra("orderId", data.get("order_id"));
                    /*intent.putExtra("rate", rate );
                    Log.e("RATE", "SENT -> " + rate);*/
                        ApplicationPrefs applicationPrefs = new ApplicationPrefs(getApplicationContext());
                        prefs = applicationPrefs.getInstance(getApplicationContext());
//                    prefs.setRate(true);
//                    Log.e("professionar_completed_service" , "SET -> " + prefs.getRate());
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        sendNotification(data.get("title"), data.get("message"), data.get("notification_for"), data.get("order_id"), null, null);
                    }
                } else if (data.get("type").equalsIgnoreCase("professionar_location")) {
                    if (data.containsKey("message")) {
                        String CHANNEL_ID = "my_channel_07";
                        CharSequence CHANNEL_NAME = "Professionar";
                        String CHANNEL_DESCRIPTION = "Professionar Location Update";
                        createNotificationChannel(CHANNEL_ID, CHANNEL_NAME, CHANNEL_DESCRIPTION);
//                    Intent intent = new Intent(this, TrackOrderActivity.class);
                        intent.putExtra("latitude", data.get("latitude"));
                        intent.putExtra("longitude", data.get("longitude"));
//                    prefs = ApplicationPrefs.getInstance(getApplicationContext());
//                    prefs.setLong(data.get("longitude"));
//                    prefs.setLat(data.get("latitude"));
//                    Log.e("IntentData", "  " + prefs.getLong());
//                    Log.e("IntentData", "  " + prefs.getLong());
                        //intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        /*startForegroundService(intent);*/
                        /*sendNotification(data.get("title"), data.get("message"), data.get("notification_for"), data.get("order_id"));*/
                    }
                } else if (data.get("type").equalsIgnoreCase("chat_notification")) {
                    if (data.containsKey("message")) {

                        String CHANNEL_ID = "my_channel_08";
                        CharSequence CHANNEL_NAME = "Chat Notification";
                        String CHANNEL_DESCRIPTION = "New Message Received";
                        createNotificationChannel(CHANNEL_ID, CHANNEL_NAME, CHANNEL_DESCRIPTION);
                        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(getApplicationContext());
                        Intent msgintent = new Intent("msgReceived");
                        localBroadcastManager.sendBroadcast(msgintent);
//                    Intent intent = new Intent(this, ChatActivity.class);
                        /*intent.putExtra("sender_id", data.get("sender_id"));*/
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

//                    prefs = ApplicationPrefs.getInstance(getApplicationContext());
//                    if (!prefs.getSocketConnected()){
//                        Log.e("PREFSOCKET", ""+prefs.getSocketConnected());
                        Log.e("SENDERID", "" + data.get("sender_id"));
                        sendNotification(data.get("sender_name"), data.get("message"), data.get("notification_for"), null, data.get("sender_id"), data.get("sender_name"));
                    }
                }
            }
        } catch (Exception e) {

        }
    }

    @Override
    public void onNewToken(String token) {
        Log.d(TAG, "Refreshed token: " + token);
        sendRegistrationToServer(token);
    }

    private void scheduleJob() {
        // [START dispatch_job]
        OneTimeWorkRequest work = new OneTimeWorkRequest.Builder(MyWorker.class)
                .build();
        WorkManager.getInstance().beginWith(work).enqueue();
        // [END dispatch_job]
    }

    /**
     * Handle time allotted to BroadcastReceivers.
     */
    private void handleNow() {
        Log.d(TAG, "Short lived task is done.");
    }

    /**
     * Persist token to third-party servers.
     * <p>
     * Modify this method to associate the user's FCM registration token with any
     * server-side account maintained by your application.
     *
     * @param token The new token.
     */
    private void sendRegistrationToServer(String token) {
        // TODO: Implement this method to send token to your app server.
    }

    /**
     * Create and show a simple notification containing the received FCM message.
     *
     * @param title
     * @param message FCM message body received.
     */
    Intent intent;

    @RequiresApi(api = Build.VERSION_CODES.S)
    private void sendNotification(String title, String message, String notification_for, String order_id, String sender_id, String sender_name) {
        if (Objects.equals(notification_for, "Attendance")) {
            intent = new Intent(this, AttendanceActivity.class);
            // intent.putExtra("orderId", order_id);
        }else if (Objects.equals(notification_for, "Notice")){
            intent = new Intent(this, NoticeActivity.class);
            //intent.putExtra("sender_id", sender_id);
            //intent.putExtra("sender_name", sender_name);
            Log.e("SENDERID", "In Method   "+sender_id);
        }
        // intent = new Intent(this, HomePageActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        @SuppressLint("UnspecifiedImmutableFlag") PendingIntent pendingIntent = PendingIntent.getActivity(this, 0 /* Request code */, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        String channelId = "";
        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        NotificationCompat.Builder notificationBuilder =
                new NotificationCompat.Builder(this, channelId)
                        .setSmallIcon(R.drawable.splash)
                        .setContentTitle(title)
                        .setContentText(message)
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                        .setSound(defaultSoundUri)
                        .setAutoCancel(true)
                        .setContentIntent(pendingIntent);
        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        // Since android Oreo notification channel is needed.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(channelId,
                    "Channel human readable title",
                    NotificationManager.IMPORTANCE_DEFAULT);
            notificationManager.createNotificationChannel(channel);
        }
        notificationManager.notify(0 /* ID of notification */, notificationBuilder.build());
    }

    private void createNotificationChannel(String CHANNEL_ID, CharSequence CHANNEL_NAME, String CHANNEL_DESCRIPTION) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription(CHANNEL_DESCRIPTION);
            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }
}
