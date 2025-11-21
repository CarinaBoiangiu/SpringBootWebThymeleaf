package com.studenti.SpringBootWebThymeleaf.controller;

//importuri fisiere proprii
import com.studenti.SpringBootWebThymeleaf.repository.CarteRepository;
import com.studenti.SpringBootWebThymeleaf.entity.Carte;
//importuri  din  org springframework
import org.slf4j.ILoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class CarteWebController {

    @Autowired
    CarteRepository repository;
    //Metoda initiala pentru afisare paginii
    @GetMapping({"/","/springWed"})
    public String getListaCarti(Model model){
        String s = "Lista cartilor preluate prin repository";
        model.addAttribute("str",s);
        model.addAttribute("lista", repository.findAll());
        return "carti";
    }

    @PostMapping("/adauga")
    public String adaugareCarte(
            @RequestParam("isbn") String isbn,
            @RequestParam("titlu") String titlu,
            @RequestParam("autor") String autor,
            Model model
    ){
        String mesaj;
        if(isbn.isEmpty() || titlu.isEmpty() || autor.isEmpty()){
            mesaj = "Adaugare  nu se realizeaza daca nu completati toate caracteristicile";
        }else{
            Carte carteNoua =  new Carte(isbn, titlu, autor);
            if(repository.existsById(isbn)){
                mesaj = "Adaugarea nu s-a realizat. ISBN-ul exista deja.";
            }else{
                repository.save(carteNoua);
                mesaj = "Adaugarea realizata cu succes!";
            }
        }

        model.addAttribute("str",mesaj);
        model.addAttribute("lista", repository.findAll());
        return "carti";
    }

    @PostMapping("/modifica")
    public String modificareCarte(
            @RequestParam("isbn") String isbn,
            @RequestParam("titlu") String titlu,
            @RequestParam("autor") String autor,
            Model model
    ){
        String mesaj;
        if(isbn.isEmpty()){
            mesaj = "Pentru modificare, ISBN-ul rebuie completat.";
        }else{
            Optional<Carte> optionalCarte = repository.findById(isbn);
            if(optionalCarte.isEmpty()){
                mesaj = "Nu se gasete nici o carte cu isbn-ul introdus";
            } else{
                Carte carteExistenta = optionalCarte.get();
                if(!titlu.isEmpty()) carteExistenta = new Carte(isbn, titlu, carteExistenta.getAutor());
                if(!autor.isEmpty()) carteExistenta = new Carte(isbn,carteExistenta.getTitlu(),autor);
                repository.save(carteExistenta);
                mesaj = "Cartea cu ISBN-ul "+ isbn +" a fost modificata!";
            }
        }
        model.addAttribute("str",mesaj);
        model.addAttribute("lista", repository.findAll());
        return "carti";
    }

    @PostMapping("/sterge")
    public String stergereCarte(
            @RequestParam("isbn") String isbn,
            @RequestParam("titlu") String titlu,
            @RequestParam("autor") String autor,
            Model model
    ){
        String mesaj;
        if(isbn.isEmpty()){
            mesaj =  "Pentru stergere ,ISBN-ul trebuie completat.";
        }else {
            if(repository.existsById(isbn)){
                repository.deleteById(isbn);
                mesaj  = "Carte cu ISBN-ul "+isbn+" a fost stearsa cu succes";
            }else{
                mesaj = "Stergerea nu s-a putut realiza.  Nu exista carte cu ISBN-ul "+isbn+".";
            }
        }
        model.addAttribute("str",mesaj);
        model.addAttribute("lista", repository.findAll());
        return "carti";
    }

    @PostMapping("/filtreaza")
    public String filtreazaCarti(
            @RequestParam("autor") String autor,
            Model model) {
        String mesaj;
        List<Carte> listaCarti;

        if (autor.isEmpty()) {
            listaCarti = repository.findAll();
            mesaj = "Nu a fost completat un autor. Se afișează toate cărțile.";
        } else {
            listaCarti = repository.findByAutor(autor);
            if (listaCarti.isEmpty()) {
                mesaj = "Nu s-a găsit nicio carte pentru autorul: " + autor;
            } else {
                mesaj = "Cărțile următoare aparţin autorului " + autor + ".";
            }
        }

        model.addAttribute("str", mesaj);
        model.addAttribute("lista", listaCarti);
        return "carti";
    }

}
