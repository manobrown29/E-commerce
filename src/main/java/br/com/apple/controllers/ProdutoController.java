package br.com.apple.controllers;


import br.com.apple.models.Produtos;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")

public class ProdutoController {
    private List<Produtos> produtos = List.of(
            new Produtos(1L, "Headfone Sony", "headfone sony, usado poucas vezes" , 200, "https://t4.ftcdn.net/jpg/03/28/37/93/360_F_328379347_xEKgEB2wkjAJmcqSTmrg4uKxfWrlL7D9.jpg" ),
            new Produtos(2L, "Contrle PS5", "Controle PS5, Ótimas condições" , 369, "https://images.kabum.com.br/produtos/fotos/161471/controle-sem-fio-dualsense-midnight-black-ps5-pre-venda_1621439693_gg.jpg"),
            new Produtos(3L, "Macbook Air M1", "256gb | 8 ram" , 3200, "https://www.guiadocftv.com.br/wp-content/uploads/2021/01/g-2.jpg"),
            new Produtos(4L, "Apple Homepad", "Seminovo" , 479, "https://store.storeimages.cdn-apple.com/1/as-images.apple.com/is/homepod-202210-gallery-4-thumb?wid=484&hei=286&fmt=jpeg&qlt=90&.v=cE91bnl2TXBXZVVSRGVsaHBTZ1AyeTNkU2NyUGw1UDM5WFJ3eG16c0FwTTE1amFLa2p4UFJzUmFVMGFaSVZjanZvdUZlR0V0VUdJSjBWaDVNVG95YlBUQXdoWS94RE5yRGhrZEpjVEhzakk" ),
            new Produtos(5L, "Canon DSLR", "Exelente para fotografias" , 10200, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTGxxwEsyvCDE9GCxyO7NucG_1NbebBE6314g&s" ),
            new Produtos(6L, "Ipad 10th", "Seminovo, usado poucas vezes" , 2000, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTIdpSbgvJ2jxcY9TuR7voba0RGx8xu5Y4Wpw&s")
    );

    @GetMapping
    public String getprodutos(Model model) {
        model.addAttribute("produtos", produtos);
        return "primeiraPagina";
    }


}
