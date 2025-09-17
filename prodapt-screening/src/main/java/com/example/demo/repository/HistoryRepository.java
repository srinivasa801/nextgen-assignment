package com.example.demo.repository;


import com.example.demo.entity.History;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for {@link History} entity.
 *
 * <p>This interface extends {@link JpaRepository}, which provides
 * CRUD operations and pagination/sorting out of the box.
 *
 * <p>By default, it will manage {@link History} entities with
 * a primary key of type {@link Long}.
 *
 * <p>Example usage:
 * <pre>
 *     @Autowired
 *     private HistoryRepository historyRepository;
 *
 *     // Save a new history record
 *     historyRepository.save(new History("original", "result", LocalDateTime.now()));
 *
 *     // Fetch all history records
 *     List&lt;History&gt; records = historyRepository.findAll();
 * </pre>
 *
 *  *
 *  * @author srinivasa
 *
 */

@Repository
public interface HistoryRepository extends JpaRepository<History, Long> {
}