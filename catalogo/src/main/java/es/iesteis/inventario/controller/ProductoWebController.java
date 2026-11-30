package es.iesteis.inventario.controller;

import es.iesteis.inventario.dto.ProductoEntrada;
import es.iesteis.inventario.service.CatalogoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProductoWebController {
    private final CatalogoService catalogo;

    private final boolean usarTailwind;

    public ProductoWebController(CatalogoService catalogo,
                                 @Value("${catalogo.tailwind:false}") boolean usarTailwind) {
        this.catalogo = catalogo;
        this.usarTailwind = usarTailwind;
    }

    @ModelAttribute("usarTailwind")
    public boolean usarTailwind() {
        return usarTailwind;
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/productos";
    }

    @GetMapping("/productos")
    public String listado(@RequestParam(defaultValue = "") String nombre, Model modelo) {
        modelo.addAttribute("productos", catalogo.listar(nombre));
        modelo.addAttribute("nombre", nombre);
        return "productos";
    }

    @GetMapping("/productos/nuevo")
    public String formulario(Model modelo) {
        modelo.addAttribute("producto", new ProductoEntrada("", ""));
        return "form-producto";
    }

    @PostMapping("/productos")
    public String crear(@Valid @ModelAttribute("producto") ProductoEntrada entrada,
                       BindingResult resultado, RedirectAttributes redireccion) {
        if (resultado.hasErrors()) {
            return "form-producto";
        }
        var producto = catalogo.crear(entrada);
        redireccion.addFlashAttribute("mensaje", "Producto guardado: " + producto.nombre());
        return "redirect:/productos";
    }
}
