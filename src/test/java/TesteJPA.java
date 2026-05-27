import com.agenda.modelo.Contato;
import com.agenda.modelo.Endereco;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Arrays;

public class TesteJPA {
    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("AgendaPU");
        EntityManager em = emf.createEntityManager();

        Contato c1 = new Contato();
        c1.setNome("CHUCA PEREIRA");
                c1.setEmail("jucapereira@email.com");
        Endereco e1 = new Endereco();
        e1.setLogradouro("av.pintópolis, n 666.");
        e1.setCidade("Boquetópolis");

        c1.adicionarEndereco(e1);

        em.getTransaction().begin();

        try {
            em.persist(c1);
            em.getTransaction().commit();
        }catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Erro: " + e.getMessage());
        }finally {
            em.close();
            emf.close();
        }

    }
}
