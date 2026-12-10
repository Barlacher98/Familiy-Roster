package com.familyroster.app;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * Family Roster: shows the roster web app (published on GitHub Pages) full screen.
 * A link "familyroster://open?r=ID" (from the web page's "Open in app" button) or the roster
 * link itself opens that roster. The page keeps the last roster for offline use.
 */
public class MainActivity extends Activity {

    static final String SITE = "https://barlacher98.github.io/Familiy-Roster/";
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.parseColor("#0c2440"));
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        String vn;
        try {
            vn = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (Exception e) {
            vn = "1";
        }
        s.setUserAgentString(s.getUserAgentString() + " FamilyRosterApp/" + vn + (isDark() ? " dark" : " light"));
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String u = request.getUrl().toString();
                if (u.startsWith(SITE)) return false;
                if (u.startsWith("familyroster:")) {
                    view.loadUrl(siteUrl(request.getUrl()));
                    return true;
                }
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, request.getUrl()));
                } catch (ActivityNotFoundException ignored) {
                }
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                sendTheme();
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                if (request.isForMainFrame()) {
                    view.loadDataWithBaseURL(null, "<html><body style='font:18px sans-serif;padding:40px 24px;text-align:center;color:#14202e'>"
                            + "<h2>No connection</h2><p>The roster couldn't be loaded. Check the internet connection.</p>"
                            + "<button style='font:inherit;padding:12px 22px;border:0;border-radius:10px;background:#1f6fd1;color:#fff' "
                            + "onclick=\"location.href='" + SITE + "'\">Try again</button></body></html>", "text/html", "utf-8", null);
                }
            }
        });
        setContentView(web);
        web.loadUrl(siteUrl(getIntent().getData()));
    }

    /** The phone's light/dark setting (the web view itself only sees this app's light theme). */
    boolean isDark() {
        return (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
    }

    void sendTheme() {
        if (web != null) web.evaluateJavascript("window.__setSysDark&&__setSysDark(" + isDark() + ")", null);
    }

    @Override
    public void onConfigurationChanged(Configuration c) {
        super.onConfigurationChanged(c);
        sendTheme();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getData() != null) web.loadUrl(siteUrl(intent.getData()));
    }

    /** Turns familyroster://open?r=ID or the https roster link into the page address with #r=ID. */
    static String siteUrl(Uri u) {
        if (u == null) return SITE;
        if ("https".equals(u.getScheme())) return u.toString();
        String q = u.getEncodedQuery();
        if (q == null || q.isEmpty()) q = u.getEncodedFragment();
        return q == null || q.isEmpty() ? SITE : SITE + "#" + q;
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
