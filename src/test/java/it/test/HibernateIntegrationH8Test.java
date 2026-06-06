package it.test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.catchThrowable;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@DirtiesContext
@Tag("h8")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestJpaConfig.class)
class HibernateIntegrationH8Test {

	@PersistenceContext
	EntityManager em;

	@Test
	void debugEntityManager() {
		System.out.println("EM class = " + em.getClass());
		System.out.println("EM = " + em);
		System.out.println("HibernateVersion = " + org.hibernate.Version.getVersionString());
	}

	@Test
	void shouldFailCreatingSharedEntityManagerQueryProxyForNativeNamedQuery() {
		var thrown = catchThrowable(() -> em.createNamedQuery("User.findByNativeNamedQueryWithPageable"));

		thrown.printStackTrace(System.err);

		assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
	}

}