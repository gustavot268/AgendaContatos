package com.agenda.modelo;
import java.util.ArrayList;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

//JAVABEAN -- > atributos privados, gets, sets, construtor vazio, toString
@Entity // define qie a classe sera uma tabela no banco de dados
public class Contato {
    @Id //O campo id será uma chave primaria (primaria key)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String nome;
    @Column(unique = true)
    private String email;

    @OneToMany(mappedBy = "contato", cascade = CascadeType.ALL)
    private List <Endereco> endereco = new ArrayList<>();

    public Contato() {

    }


    public List<Endereco> getEndereco() {
        return endereco;
    }

    public void setEndereco(List<Endereco> endereco) {
        this.endereco = endereco;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void adicionarEndereco(Endereco endereco){
        this.endereco.add(endereco);
    }
    @Override
    public String toString() {
        return "Contato{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", endereco=" + endereco +
                '}';
    }


}
