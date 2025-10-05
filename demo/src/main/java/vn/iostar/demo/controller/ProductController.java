package vn.iostar.demo.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.iostar.demo.dto.ProductDto;
import vn.iostar.demo.service.CategoryService;
import vn.iostar.demo.service.ProductService;

@Controller
@RequestMapping("/admin/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.findAll());
        return "admin/products";
    }

    private void addCategoriesToModel(Model model) {
        model.addAttribute("categories", categoryService.findAll());
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("productDto", new ProductDto());
        addCategoriesToModel(model);
        return "admin/product-form";
    }

    @PostMapping("/add")
    public String addProduct(@Valid @ModelAttribute("productDto") ProductDto productDto,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            addCategoriesToModel(model);
            return "admin/product-form";
        }
        productService.save(productDto);
        redirectAttributes.addFlashAttribute("success", "Thêm sản phẩm thành công!");
        return "redirect:/admin/products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        ProductDto productDto = productService.findById(id)
                .map(product -> {
                    ProductDto dto = new ProductDto();
                    dto.setId(product.getId());
                    dto.setName(product.getName());
                    dto.setDescription(product.getDescription());
                    dto.setPrice(product.getPrice());
                    dto.setCategoryId(product.getCategory().getId());
                    return dto;
                }).orElseThrow(() -> new IllegalArgumentException("Invalid product Id: " + id));
        model.addAttribute("productDto", productDto);
        addCategoriesToModel(model);
        return "admin/product-form";
    }

    @PostMapping("/edit/{id}")
    public String updateProduct(@PathVariable Long id,
                                @Valid @ModelAttribute("productDto") ProductDto productDto,
                                BindingResult bindingResult,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        productDto.setId(id);
        if (bindingResult.hasErrors()) {
            addCategoriesToModel(model);
            return "admin/product-form";
        }
        productService.update(productDto);
        redirectAttributes.addFlashAttribute("success", "Cập nhật sản phẩm thành công!");
        return "redirect:/admin/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        productService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Xóa sản phẩm thành công!");
        return "redirect:/admin/products";
    }
}
