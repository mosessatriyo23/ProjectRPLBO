package com.rplbo.ukdw.todolistfix.agent;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;

/**
 * Membuat klien Claude.
 * - Kredensial dibaca SDK dari environment (ANTHROPIC_API_KEY), tidak pernah ditanam di kode.
 * - PINNACLE_API_BASE_URL: arahkan ke backend proxy (untuk juri) supaya key tetap di server.
 * - PINNACLE_MODEL: ganti model tanpa ubah kode.
 */
public final class ClaudeClientFactory {

    public static final String DEFAULT_MODEL = "claude-opus-5-5";

    private ClaudeClientFactory() {}

    public static AnthropicClient create() {
        AnthropicOkHttpClient.Builder builder = AnthropicOkHttpClient.builder().fromEnv();
        String baseUrl = System.getenv("PINNACLE_API_BASE_URL");
        if (baseUrl != null && !baseUrl.isBlank()) {
            builder.baseUrl(baseUrl);
        }
        return builder.build();
    }

    public static String model() {
        String m = System.getenv("PINNACLE_MODEL");
        return m == null || m.isBlank() ? DEFAULT_MODEL : m;
    }
}
