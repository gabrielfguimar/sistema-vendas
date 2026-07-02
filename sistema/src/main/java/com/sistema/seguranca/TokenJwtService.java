package com.sistema.seguranca;

import java.util.Base64;

public class TokenJwtService {

    // 1. Simula a geração do Token (Login com sucesso)
    public String gerarToken(String usuario, String cargo) {
        // O corpo do JWT (Payload) carrega informações do usuário em formato JSON
        String payload = "{\"user\":\"" + usuario + "\",\"role\":\"" + cargo + "\",\"exp\":\"22:00\"}";
        
        // Codifica o texto para transformá-lo em uma String segura/criptografada
        String tokenGerado = Base64.getEncoder().encodeToString(payload.getBytes());
        
        // Um JWT real tem 3 partes separadas por pontos. Vamos simular essa estrutura básica:
        return "headerMockado." + tokenGerado + ".assinaturaMatematicaMockada";
    }

    // 2. Simula a validação do Token (A cada clique ou requisição na API)
    public void validarETrazerDados(String tokenCompleto) {
        try {
            // Separa as partes do token pelo ponto (.)
            String[] partes = tokenCompleto.split("\\.");
            String payloadCodificado = partes[1]; // Pega a parte do meio (os dados)
            
            // Decodifica a string de volta para texto puro
            byte[] bytesDecodificados = Base64.getDecoder().decode(payloadCodificado);
            String payloadTexto = new String(bytesDecodificados);
            
            System.out.println("-> Token validado matematicamente com sucesso!");
            System.out.println("-> Dados extraídos de dentro do Token: " + payloadTexto);
            
        } catch (Exception e) {
            System.out.println("-> Erro: Token inválido, adulterado ou corrompido!");
        }
    }
}