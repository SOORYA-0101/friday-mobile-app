package app.friday.reminders;
import android.content.*;
import android.media.*;
import android.os.*;
import android.speech.tts.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class Speak extends BroadcastReceiver {
    public void onReceive(Context c, Intent i) {
        PendingResult pending = goAsync();
        Handler main = new Handler(Looper.getMainLooper());
        PowerManager.WakeLock lock = c.getSystemService(PowerManager.class).newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "friday:reminder");
        lock.acquire(9000);
        TextToSpeech[] voice = new TextToSpeech[1];
        AtomicBoolean finished = new AtomicBoolean();
        Runnable finish = () -> {
            if (!finished.compareAndSet(false,true)) return;
            if (voice[0] != null) voice[0].shutdown();
            if (lock.isHeld()) lock.release();
            pending.finish();
        };
        main.postDelayed(finish, 8500);
        ToneGenerator tone = new ToneGenerator(AudioManager.STREAM_ALARM, 85);
        tone.startTone(ToneGenerator.TONE_PROP_BEEP2, 500);
        main.postDelayed(tone::release, 550);
        voice[0] = new TextToSpeech(c.getApplicationContext(), status -> main.postDelayed(() -> {
            if (finished.get()) return;
            if (status != TextToSpeech.SUCCESS) { finish.run(); return; }
            voice[0].setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ALARM).setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build());
            voice[0].setOnUtteranceProgressListener(new UtteranceProgressListener() {
                public void onStart(String id) {}
                public void onDone(String id) { main.post(finish); }
                public void onError(String id) { main.post(finish); }
            });
            voice[0].speak("Hey sir, this is Friday. " + i.getStringExtra("message"), TextToSpeech.QUEUE_FLUSH, null, "reminder");
        }, 550));
    }
}
