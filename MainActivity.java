package com.rupkotha.app;

import android.app.Activity;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.util.Locale;

public class MainActivity extends Activity {
    private TextToSpeech tts;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        tts = new TextToSpeech(this, status -> {});
        WebView w = new WebView(this);
        w.getSettings().setJavaScriptEnabled(true);
        w.getSettings().setMediaPlaybackRequiresUserGesture(false);
        w.addJavascriptInterface(this, "Android");
        w.loadUrl("file:///android_asset/index.html");
        setContentView(w);
    }

    @JavascriptInterface
    public void speak(String text, String lang) {
        tts.setLanguage(Locale.forLanguageTag(lang));
        tts.setSpeechRate(0.75f);
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "x");
    }

    @JavascriptInterface
    public void stop() { tts.stop(); }

    @Override
    protected void onPause() { super.onPause(); tts.stop(); }

    @Override
    protected void onDestroy() { tts.shutdown(); super.onDestroy(); }
}
