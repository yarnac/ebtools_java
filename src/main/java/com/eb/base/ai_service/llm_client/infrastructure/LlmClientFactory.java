package com.eb.base.ai_service.llm_client.infrastructure;

import com.eb.base.GlobaleEinstellungen;
import com.eb.base.ai_service.AiServiceConfig;
import com.eb.base.ai_service.llm_client.api.LlmRequest;
import com.eb.base.ai_service.llm_client.infrastructure.anthropic.AnthropicClient;
import com.eb.base.ai_service.llm_client.infrastructure.ollama.OllamaClient;
import com.eb.base.ai_service.llm_client.infrastructure.openai.OpenAiClient;
import com.eb.base.crypt.algorithmes.deprecated.Twofish_Crypter;

import java.io.IOException;
import java.net.http.HttpClient;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LlmClientFactory {

    private static String openAiKey;
    private static String anthropicKey;

    private static void loadKeys()
    {
        try {
            String fileName = AiServiceConfig.current().getGeheimnisFileName();
            String pwd = GlobaleEinstellungen.getSimplePassword();
            List<String> lines = Files.readAllLines(Path.of((fileName)));
            String decrypted0 = new Twofish_Crypter().decryptString(lines.get(0), pwd);
            String decrypted1 = new Twofish_Crypter().decryptString(lines.get(1), pwd);
            String encrypted0 = new Twofish_Crypter().encryptString(decrypted0, pwd);
            String encrypted1 = new Twofish_Crypter().encryptString(decrypted1, pwd);

            openAiKey = decrypted0.substring(decrypted0.indexOf("=")+1);
            anthropicKey = decrypted1.substring(decrypted1.indexOf("=")+1);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public LlmClientFactory() {
        modelProvider = new LlmModelProvider();

        List<String> lines = null;
    }

    private LlmModelProvider modelProvider;

    public static String getAnthropicApiKey() {
        if (anthropicKey==null)
            loadKeys();

        return anthropicKey;
    }

    public static String getOpenAiKey() {
        if (openAiKey==null)
            loadKeys();
        return openAiKey;
    }


    public ILlmClient getLlmClient(LlmRequest request) {

        String modelName = request.getModel();

        LlmModel model = modelProvider.getModel(modelName);

        if (model == null) {
            throw new IllegalArgumentException("Model not found: " + modelName);
        }

        if (model.isAnthropic())
            return new AnthropicClient(HttpClient.newHttpClient(), getAnthropicApiKey());
        if (model.isOpenAi())
            return new OpenAiClient(HttpClient.newHttpClient(), getOpenAiKey());
        if (model.isOllama())
            return new OllamaClient(HttpClient.newHttpClient());

        throw new IllegalArgumentException("Provider not found: " + modelName);
    }
}
