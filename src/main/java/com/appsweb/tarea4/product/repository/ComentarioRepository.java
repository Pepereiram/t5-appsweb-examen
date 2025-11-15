package com.appsweb.tarea4.product.repository;
import com.appsweb.tarea4.product.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    long countByFotoId(Integer fotoId);
    List<Comentario> findByFotoId(Integer fotoId);

    @Transactional
    void deleteByFotoId(Integer fotoId);
}
