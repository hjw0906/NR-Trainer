package com.nrtrainer.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    private static final int REQ_OPEN = 1001;
    private static final int REQ_SAVE = 1002;
    private static final int MAX_FILE_BYTES = 15 * 1024 * 1024;
    private WebView webView;
    private String pendingContent;
    private String pendingFilename = "nr-trainer-save.json";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(android.graphics.Color.rgb(10, 13, 16));
        getWindow().setNavigationBarColor(android.graphics.Color.rgb(10, 13, 16));
        webView = new WebView(this);
        webView.setBackgroundColor(android.graphics.Color.rgb(10, 13, 16));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient());
        webView.addJavascriptInterface(new AndroidBridge(), "NRAndroid");
        setContentView(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }

    public class AndroidBridge {
        @JavascriptInterface
        public void openJson() {
            runOnUiThread(() -> {
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("*/*");
                intent.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"application/json", "text/plain", "application/octet-stream"});
                startActivityForResult(intent, REQ_OPEN);
            });
        }

        @JavascriptInterface
        public void exportJson(String filename, String content) {
            if (content == null || content.getBytes(StandardCharsets.UTF_8).length > MAX_FILE_BYTES) {
                toast("파일이 너무 크거나 내용이 비어 있습니다.");
                return;
            }
            pendingContent = content;
            pendingFilename = (filename == null || filename.trim().isEmpty()) ? "nr-trainer-save.json" : filename;
            runOnUiThread(() -> {
                Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("application/json");
                intent.putExtra(Intent.EXTRA_TITLE, pendingFilename);
                startActivityForResult(intent, REQ_SAVE);
            });
        }

        @JavascriptInterface
        public void toast(String message) {
            MainActivity.this.toast(message);
        }
    }

    private void toast(String message) {
        runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null || data.getData() == null) return;
        Uri uri = data.getData();
        if (requestCode == REQ_OPEN) {
            try (InputStream in = getContentResolver().openInputStream(uri);
                 ByteArrayOutputStream out = new ByteArrayOutputStream()) {
                if (in == null) throw new IllegalStateException("파일을 열 수 없습니다.");
                byte[] buffer = new byte[8192];
                int count;
                while ((count = in.read(buffer)) != -1) {
                    out.write(buffer, 0, count);
                    if (out.size() > MAX_FILE_BYTES) throw new IllegalStateException("15MB를 초과하는 파일은 지원하지 않습니다.");
                }
                String content = out.toString("UTF-8");
                String name = getDisplayName(uri);
                JSONObject payload = new JSONObject();
                payload.put("name", name);
                payload.put("content", content);
                webView.evaluateJavascript("window.onNativeFileLoaded(" + JSONObject.quote(payload.toString()) + ")", null);
            } catch (Exception e) {
                toast("불러오기 실패: " + e.getMessage());
            }
        } else if (requestCode == REQ_SAVE) {
            try (OutputStream out = getContentResolver().openOutputStream(uri, "w")) {
                if (out == null || pendingContent == null) throw new IllegalStateException("저장할 수 없습니다.");
                out.write(pendingContent.getBytes(StandardCharsets.UTF_8));
                out.flush();
                pendingContent = null;
                toast("파일을 내보냈습니다.");
                webView.evaluateJavascript("window.onNativeExportComplete && window.onNativeExportComplete()", null);
            } catch (Exception e) {
                toast("내보내기 실패: " + e.getMessage());
            }
        }
    }

    private String getDisplayName(Uri uri) {
        try (android.database.Cursor cursor = getContentResolver().query(uri, new String[]{android.provider.OpenableColumns.DISPLAY_NAME}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                int index = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME);
                if (index >= 0) return cursor.getString(index);
            }
        } catch (Exception ignored) { }
        return "selected.json";
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
