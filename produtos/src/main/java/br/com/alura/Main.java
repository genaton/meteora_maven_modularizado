package br.com.alura;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

import com.opencsv.bean.CsvToBeanBuilder;

import br.com.alura.model.Protudo;


public class Main {
    public static void main(String[] args) throws FileNotFoundException{
        List<Protudo> produtos = new CsvToBeanBuilder(new FileReader("src/main/resources/products.csv"))
       .withType(Protudo.class).build().parse();

       for (Protudo produto : produtos) {
        System.out.println(produto);
        
       }

    //    TraduzProdutoService traduzProdutoService = new TraduzProdutoService();
       
    //    for (Protudo protudo : produtos) {
    //     traduzProdutoService.traduzir(protudo);
    //     System.out.println(protudo);
        
    //    }
    }

}