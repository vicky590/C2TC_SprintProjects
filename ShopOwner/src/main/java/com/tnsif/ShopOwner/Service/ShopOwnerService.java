package com.tnsif.ShopOwner.Service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.ShopOwner.Entity.ShopOwner;
import com.tnsif.ShopOwner.Repository.ShopOwnerRepository;

@Service
public class ShopOwnerService {

    @Autowired
    private ShopOwnerRepository repository;

    public List<ShopOwner> listAll() {
        return repository.findAll();
    }

    public ShopOwner get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ShopOwner not found with id: " + id));
    }

    public ShopOwner save(ShopOwner shopOwner) {
        return repository.save(shopOwner);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ShopOwner not found with id: " + id);
        }
        repository.deleteById(id);
    }
}

