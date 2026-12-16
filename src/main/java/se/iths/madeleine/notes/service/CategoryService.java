package se.iths.madeleine.notes.service;

import org.springframework.stereotype.Service;
import se.iths.madeleine.notes.model.Category;
import se.iths.madeleine.notes.repository.CategoryRepository;

import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ogiltigt");
        }
        Category category = new Category("kategori1");
        return categoryRepository.save(category);
    }

    public Optional<Category> findById(String id) {
        if (!(id == null || id.isBlank())) {
            return categoryRepository.findById(id);
        } else {
            throw new RuntimeException("kategori finns inte");
        }
    }


}
