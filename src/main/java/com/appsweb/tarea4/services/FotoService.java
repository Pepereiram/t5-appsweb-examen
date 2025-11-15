package com.appsweb.tarea4.services;

import java.io.IOException;
import java.io.File;
import java.util.List;
import java.util.UUID;
import java.awt.*;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;

import java.util.Random;

import com.appsweb.tarea4.product.repository.ComentarioRepository;
import com.appsweb.tarea4.product.repository.FotoRepository;
import com.appsweb.tarea4.product.Foto;
import com.appsweb.tarea4.product.Producto;
import com.appsweb.tarea4.product.Tipo;
import com.appsweb.tarea4.product.repository.ProductoRepository;

@Service
public class FotoService {
    @Autowired
    private FotoRepository fotoRepository;
    @Autowired
    private ComentarioRepository comentarioRepository;
    
    @Autowired
    private ProductoRepository productoRepository;

    ObjectMapper objectMapper = new ObjectMapper();

    private static final Random RANDOM = new Random();

    // Ruta base para guardar las imágenes
    private static final String BASE_DIR = "./src/main/resources/static/uploads/";

    private Data data;

    public Data getData() {
        return data;
    }

    @PostConstruct
    public void postConstruct() {
        init();
    }

    public void init() {
        try {
            data = objectMapper.readValue(new File("src/main/resources/static/json/fakedata.json"), Data.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Foto> getAllFotos() {
        return fotoRepository.findAll();
    }

    public Foto getFotoById(int id) {
        return fotoRepository.findById(id).orElse(null);
    }

    public void saveFotoReal(MultipartFile file, Integer productId) throws IOException{
        String uuidFileName = UUID.randomUUID().toString();

        BufferedImage originalImage = ImageIO.read(file.getInputStream());

        // Crear y guardar la imagen de 120x120
        BufferedImage smallImage = resizeImage(originalImage, 120, 120);
        saveImage(smallImage, uuidFileName, "small/");

        // Crear y guardar la imagen de 640x480
        BufferedImage largeImage = resizeImage(originalImage, 640, 480);
        saveImage(largeImage, uuidFileName, "medium/");
        // Crear y guardar la imagen de 1000x1000
        BufferedImage bigImage = resizeImage(originalImage, 1000, 1000);
        saveImage(bigImage, uuidFileName, "big/");

        // Guardar la información de la foto original en la base de datos
        Foto foto = new Foto(BASE_DIR, uuidFileName, productId);
        fotoRepository.save(foto);
    }

    public void saveFoto(MultipartFile file) throws IOException {

        // Creamos un producto falso para poder guardar la foto
        if (data == null || data.getNombres() == null || data.getEmails() == null ||
            data.getCelulares() == null || data.getDescripciones() == null ||
            data.getComunas() == null) {
            throw new IllegalStateException("Datos no cargados correctamente.");
        }

        String[] nombresArray = data.getNombres().toArray(new String[0]);
        String[] emailsArray = data.getEmails().toArray(new String[0]);
        String[] celularesArray = data.getCelulares().toArray(new String[0]);
        String[] descripcionesArray = data.getDescripciones().toArray(new String[0]);
        Integer[] comunasArray = data.getComunas().toArray(new Integer[0]);

        // Seleccionar datos aleatorios
        String nombreProductor = nombresArray[RANDOM.nextInt(nombresArray.length)];
        String emailProductor = emailsArray[RANDOM.nextInt(emailsArray.length)];
        String celularProductor = celularesArray[RANDOM.nextInt(celularesArray.length)];
        String descripcionProducto = descripcionesArray[RANDOM.nextInt(descripcionesArray.length)];
        int comunaProducto = comunasArray[RANDOM.nextInt(comunasArray.length)];

        // Crear y guardar el producto ficticio
        Producto producto = new Producto();
        producto.setTipo(Tipo.fruta);  // Tipo de producto ficticio
        producto.setDescripcion(descripcionProducto);
        producto.setComunaId(comunaProducto);  // Comuna ficticia
        producto.setNombreProductor(nombreProductor);
        producto.setEmailProductor(emailProductor);
        producto.setCelularProductor(celularProductor);

        // Guardar el producto ficticio en la base de datos
        producto = productoRepository.save(producto);

        String uuidFileName = UUID.randomUUID().toString();

        BufferedImage originalImage = ImageIO.read(file.getInputStream());

        // Crear y guardar la imagen de 120x120
        BufferedImage smallImage = resizeImage(originalImage, 120, 120);
        saveImage(smallImage, uuidFileName, "small/");

        // Crear y guardar la imagen de 640x480
        BufferedImage largeImage = resizeImage(originalImage, 640, 480);
        saveImage(largeImage, uuidFileName, "medium/");
        // Crear y guardar la imagen de 1000x1000
        BufferedImage bigImage = resizeImage(originalImage, 1000, 1000);
        saveImage(bigImage, uuidFileName, "big/");

        // Guardar la información de la foto original en la base de datos
        Foto foto = new Foto(BASE_DIR, uuidFileName, producto.getId());
        fotoRepository.save(foto);
    }

    private BufferedImage resizeImage(BufferedImage originalImage, int width, int height) {
        BufferedImage resizedImage = new BufferedImage(width, height, originalImage.getType());
        Graphics2D g = resizedImage.createGraphics();
        g.drawImage(originalImage, 0, 0, width, height, null);
        g.dispose();
        return resizedImage;
    }

    private void saveImage(BufferedImage image, String originalFileName, String prefix) throws IOException {
        String fileNameWithExtension = originalFileName + ".jpg";
        File outputFile = new File(BASE_DIR + prefix + fileNameWithExtension);
        ImageIO.write(image, "jpg", outputFile);
    }

    public long countComentariosByFotoId(Long fotoId) {
        return comentarioRepository.countByFotoId(fotoId.intValue());
    }

    public Foto getFotoByNombreArchivo(String nombreArchivo) {
        return fotoRepository.findByNombreArchivo(nombreArchivo);
    }

    public Page<Foto> getPaginas(Pageable pageable) {
        return fotoRepository.findAll(pageable);
    }

    public List<Foto> findAll() {
        return fotoRepository.findAll();
    }

    public void deleteFoto(Foto foto) {
        fotoRepository.delete(foto);
        File file = new File(foto.getRutaArchivo() + "small/" + foto.getNombreArchivo() + ".jpg");
        file.delete();
        file = new File(foto.getRutaArchivo() + "medium/" + foto.getNombreArchivo() + ".jpg");
        file.delete();
        file = new File(foto.getRutaArchivo() + "big/" + foto.getNombreArchivo() + ".jpg");
        file.delete();
    }
}