package br.com.alura.service;

import java.util.Map;

import org.springframework.web.client.RestTemplate;

import br.com.alura.model.Protudo;
// import net.suuft.libretranslate.Language;
// import net.suuft.libretranslate.Translator;
// import net.suuft.libretranslate.type.TranslateResponse;

public class TraduzProdutoService {

    
    private final RestTemplate rest = new RestTemplate();
    private final String url = "https://libretranslate.de/translate";

    // public void traduzir(Protudo p) {

    //     TranslateResponse nomeResp = rest.postForObject(url, Map.of(
    //         "q", p.getName(),
    //         "source", "en",
    //         "target", "pt",
    //         "format", "text"
    //     ), TranslateResponse.class);

    //     TranslateResponse categoriaResp = rest.postForObject(url, Map.of(
    //         "q", p.getCategory(),
    //         "source", "en",
    //         "target", "pt",
    //         "format", "text"
    //     ), TranslateResponse.class);

    //     TranslateResponse descricaoResp = rest.postForObject(url, Map.of(
    //         "q", p.getDescription(),
    //         "source", "en",
    //         "target", "pt",
    //         "format", "text"
    //     ), TranslateResponse.class);

    //     p.setName(nomeResp.getTranslatedText());
    //     p.setCategory(categoriaResp.getTranslatedText());
    //     p.setDescription(descricaoResp.getTranslatedText());
    // }
}

    // public TraduzProdutoService() {
    //     Translator.setUrlApi("https://translate.astian.org");
    // }

    // public void traduzir(Protudo protudo){

    //     String nome = Translator.translate(Language.ENGLISH, Language.PORTUGUESE, protudo.getName());
    //     String categoria = Translator.translate(Language.ENGLISH, Language.PORTUGUESE, protudo.getCategory());
    //     String descricao = Translator.translate(Language.ENGLISH, Language.PORTUGUESE, protudo.getDescription());

    //     protudo.setName(nome);
    //     protudo.setCategory(categoria);
    //     protudo.setDescription(descricao);
        

    // }




