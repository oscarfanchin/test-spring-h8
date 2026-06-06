package it.test;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
@DirtiesContext
@Tag("h7")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
@Transactional
class HibernateIntegrationH7Test {

    @PersistenceContext
    EntityManager em;

    @Test
    void debugEntityManager() {
        System.out.println("EM class = " + em.getClass());
        System.out.println("EM = " + em);
        System.out.println("HibernateVersion = " + org.hibernate.Version.getVersionString());
    }

    @Test
    void shouldCreateNativeNamedQueryWithPageableWhenResultIsEmpty() {
        var query = em.createNamedQuery(
                "User.findByNativeNamedQueryWithPageable"
        );

        var result = query
                .setFirstResult(0)
                .setMaxResults(10)
                .getResultList();

        assertThat(result).isEmpty();
    }
}