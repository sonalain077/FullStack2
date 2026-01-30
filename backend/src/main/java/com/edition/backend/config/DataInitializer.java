package com.edition.backend.config;

import com.edition.backend.model.Book;
import com.edition.backend.model.Category;
import com.edition.backend.model.Role;
import com.edition.backend.model.User;
import com.edition.backend.repository.BookRepository;
import com.edition.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Créer un utilisateur admin
        User admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ROLE_ADMIN)
                .build();
        userRepository.save(admin);

        // Créer un utilisateur normal
        User user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("user123"))
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(user);

        // Créer quelques livres de test
        Book book1 = Book.builder()
                .title("Les Misérables")
                .author("Victor Hugo")
                .isbn("978-2070409228")
                .price(12.50)
                .description("Un chef-d'œuvre de la littérature française")
                .category(Category.ROMAN)
                .publicationYear(1862)
                .build();
        bookRepository.save(book1);

        Book book2 = Book.builder()
                .title("Les Fleurs du Mal")
                .author("Charles Baudelaire")
                .isbn("978-2070367201")
                .price(8.90)
                .description("Recueil de poèmes de Baudelaire")
                .category(Category.POESIE)
                .publicationYear(1857)
                .build();
        bookRepository.save(book2);

        Book book3 = Book.builder()
                .title("Le Cid")
                .author("Pierre Corneille")
                .isbn("978-2070380268")
                .price(5.50)
                .description("Tragi-comédie en cinq actes")
                .category(Category.THEATRE)
                .publicationYear(1637)
                .build();
        bookRepository.save(book3);

        System.out.println("✅ Données de test initialisées !");
        System.out.println("👤 Admin: username=admin, password=admin123");
        System.out.println("👤 User: username=user, password=user123");
    }
}