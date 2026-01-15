package io.bootify.library_management.repos;

import io.bootify.library_management.domain.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PublisherRepository extends JpaRepository<Publisher, Integer> {
}
