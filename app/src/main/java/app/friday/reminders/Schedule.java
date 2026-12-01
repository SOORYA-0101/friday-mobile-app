package app.friday.reminders;
import android.app.*;
import android.content.*;
import android.net.Uri;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class Schedule extends BroadcastReceiver {
    public void onReceive(Context c, Intent request) {
        try {
            AlarmManager alarms = c.getSystemService(AlarmManager.class);
            if (!alarms.canScheduleExactAlarms()) { setResultData("allow exact alarms"); return; }
            long time = request.getLongExtra("time", 0);
            String message = new String(Base64.decode(request.getStringExtra("message"), Base64.URL_SAFE), StandardCharsets.UTF_8);
            if (time <= System.currentTimeMillis() || message.trim().isEmpty()) return;
            Intent speak = new Intent(c, Speak.class).setData(Uri.parse("friday:" + UUID.randomUUID())).putExtra("message", message);
            PendingIntent alarm = PendingIntent.getBroadcast(c, 0, speak, PendingIntent.FLAG_IMMUTABLE);
            alarms.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, time, alarm);
            setResultData("friday-saved");
        } catch (RuntimeException e) { setResultData("schedule failed"); }
    }
}
