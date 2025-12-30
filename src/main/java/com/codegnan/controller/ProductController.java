package com.codegnan.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.codegnan.model.Product;
import com.codegnan.service.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @RequestMapping(method = RequestMethod.GET)
    public ModelAndView listProducts() {
        List<Product> products = service.getAllProducts();
        return new ModelAndView("product-list", "products", products);
    }

    @RequestMapping(value = "/new", method = RequestMethod.GET)
    public ModelAndView showForm() {
        return new ModelAndView("product-form", "product", new Product());
    }

    @RequestMapping(method = RequestMethod.POST)
    public String saveProduct(@ModelAttribute("product") Product product) {
        service.addProduct(product);
        return "redirect:/products";
    }

    @RequestMapping(value = "/edit/{id}", method = RequestMethod.GET)
    public ModelAndView editProduct(@PathVariable Long id) {
        Product product = service.getProductById(id);
        return new ModelAndView("product-form", "product", product);
    }

    @RequestMapping(value = "/delete/{id}", method = RequestMethod.GET)
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "redirect:/products";
    }
}
