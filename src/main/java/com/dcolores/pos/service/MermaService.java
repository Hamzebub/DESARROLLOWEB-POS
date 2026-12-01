package com.dcolores.pos.service;

import com.dcolores.pos.entity.Kardex;
import com.dcolores.pos.entity.Merma;
import com.dcolores.pos.entity.Producto;
import com.dcolores.pos.entity.Usuario;
import com.dcolores.pos.repository.KardexRepository;
import com.dcolores.pos.repository.MermaRepository;
import com.dcolores.pos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MermaService {

    @Autowired
    private MermaRepository mermaRepository;
    @Autowired
    private ProductoRepository productoRepository;
    
    @Autowired
    private KardexRepository kardexRepository;
    

    @Transactional
    public Merma registrarMerma(Merma merma) {
        Producto producto = productoRepository.findById(merma.getProducto().getIdProducto())
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
            
        if (producto.getStockActual() < merma.getCantidad()) {
            throw new RuntimeException("Stock insuficiente");
        }

        // Descontar stock
        //actualizar stock
        int stockAnterior = producto.getStockActual();
        int nuevoStock = stockAnterior -merma.getCantidad();
        
        producto.setStockActual(nuevoStock);
        productoRepository.save(producto);
        
        //actualizar kardex
        Kardex kardex = new Kardex();
        Producto p = new Producto();
        p.setIdProducto(producto.getIdProducto());
        kardex.setProducto(p);
        
        Usuario u = new Usuario();
        u.setId_usuario(merma.getUsuario().getId_usuario());
        kardex.setUsuario(u);// Cajero que hizo la venta
        kardex.setTipoMovimiento("MERMA"); // O 'SALIDA_VENTA'
        kardex.setCantidad(merma.getCantidad());
        kardex.setStockAnterior(stockAnterior);
        kardex.setStockPosterior(nuevoStock);
        kardex.setReferenciaOrigen("MERMA: " + merma.getMotivo());
        kardexRepository.save(kardex);
        

        return mermaRepository.save(merma);
    }
}