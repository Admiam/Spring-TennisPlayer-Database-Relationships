package io.datajek.database_relationships;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository repo;

    @Autowired
    TournamentRepository tournamentRepo;

    public List<Category> allCategories() {
        return repo.findAll();
    }

    public Category getCategory(int id){
        return repo.findById(id).get();
    }

    public Category addCategory(Category category) {
        category.setId(0);
        return repo.save(category);
    }

    @Transactional
    public void deleteCategory(int id) {
        Category category = repo.findById(id).get();
        if (category != null) {
            // Break the association
            List<Tournament> tournaments = category.getTournaments();
            for (Tournament tournament : tournaments) {
                tournament.getPlayingCategories().remove(category);
                tournamentRepo.save(tournament);
            }
            repo.deleteById(id);
        }
    }
}