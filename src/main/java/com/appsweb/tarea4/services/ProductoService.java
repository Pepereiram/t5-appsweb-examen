package com.appsweb.tarea4.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.Formatter;
import java.util.List;
import java.util.stream.Collectors;

import com.appsweb.tarea4.product.Producto;
import com.appsweb.tarea4.product.Tipo;
import com.appsweb.tarea4.product.repository.FotoRepository;
import com.appsweb.tarea4.product.repository.ProductoRepository;
import com.appsweb.tarea4.product.repository.ProductoVerduraFrutaRepository;
import com.appsweb.tarea4.product.Comuna;
import com.appsweb.tarea4.product.Foto;
import com.appsweb.tarea4.product.ProductoVerduraFruta;
import com.appsweb.tarea4.product.ProductoVerduraFrutaId;
import com.appsweb.tarea4.product.repository.ComunaRepository;
import com.appsweb.tarea4.product.repository.TipoVerduraFrutaRepository;

@Service
public class ProductoService {

    private final String pathStatic = "./src/main/resources/static/uploads";
    private final ProductoRepository productoRepository;
    private final FotoRepository fotoRepository;
    private final ProductoVerduraFrutaRepository productoVerduraFrutaRepository;
    private final ComunaRepository comunaRepository;
    private final TipoVerduraFrutaRepository tipoVerduraFrutaRepository;

    @Autowired
    public ProductoService(ProductoRepository productoRepository,
                            FotoRepository fotoRepository,
                            ProductoVerduraFrutaRepository productoVerduraFrutaRepository,
                            ComunaRepository comunaRepository,
                            TipoVerduraFrutaRepository tipoVerduraFrutaRepository) {
        this.productoRepository = productoRepository;
        this.fotoRepository = fotoRepository;
        this.productoVerduraFrutaRepository = productoVerduraFrutaRepository;
        this.comunaRepository = comunaRepository;
        this.tipoVerduraFrutaRepository = tipoVerduraFrutaRepository;
    }

    //Guardar producto dado una instancia de Producto
    public Producto saveProducto(Producto producto) {
        productoRepository.save(producto);
        return producto;
    }


    public void addProduct(
        Tipo tipo,
        String descripcion,
        Integer comunaId,
        String nombreProductor,
        String emailProductor,
        String celularProductor,
        List<MultipartFile> fotos,
        List<Integer> productosIds) throws Exception {


        Producto producto = new Producto(
                tipo,
                descripcion,
                comunaId,
                nombreProductor,
                emailProductor,
                celularProductor);

        productoRepository.save(producto);

        // Guardamos los productos en ProductoVerduraFruta
        if (productosIds != null && !productosIds.isEmpty()) {
            for (Integer productoId : productosIds) {
                saveProductoVerduraFruta(productoId, producto.getId());
            }
        }
    }

    private void saveProductoVerduraFruta(Integer productoId, Integer tipoVerduraFrutaId) {
        //Guardamos los productos en ProductoVerduraFruta
        // Creamos un nuevo objeto de ProductoVerduraFruta
        ProductoVerduraFruta productoVerduraFruta = new ProductoVerduraFruta(productoId, tipoVerduraFrutaId);
        // Guardamos el objeto en la base de datos
        productoVerduraFrutaRepository.save(productoVerduraFruta);
    }

    public Integer findComunaIdByNombre(String comunaNombre) {
        Comuna comuna = comunaRepository.findByNombre(comunaNombre);
        return comuna != null ? comuna.getId() : null;
    }

    public List<Integer> findProductoIdsByNombres(List<String> productosNombres) {
        return productosNombres.stream()
                .map(nombre -> tipoVerduraFrutaRepository.findIdByNombre(nombre))
                .filter(id -> id != null)
                .collect(Collectors.toList());
    }

    // Funcion para obtener los productos de la base de datos.
    public List<Producto> getProductsPage(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<Producto> productoPage = productoRepository.findAll(pageable);
        return productoPage.getContent();
    }

    public Producto findById(Integer id) {
        return productoRepository.findById(id).orElse(null);
    }
}