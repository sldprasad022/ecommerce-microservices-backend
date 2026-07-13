package com.techpixe.product.serviceImpl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.techpixe.product.dto.request.CreateProductRequestDto;
import com.techpixe.product.dto.request.ReduceStockRequestDto;
import com.techpixe.product.dto.request.UpdateProductRequest;
import com.techpixe.product.dto.response.ProductResponse;
import com.techpixe.product.entity.Product;
import com.techpixe.product.enums.Category;
import com.techpixe.product.exception.ForbiddenException;
import com.techpixe.product.exception.InsufficientStockException;
import com.techpixe.product.exception.ProductAlreadyExistsException;
import com.techpixe.product.exception.ProductInactiveException;
import com.techpixe.product.exception.ProductNotFoundException;
import com.techpixe.product.mapper.ProductMapper;
import com.techpixe.product.repository.ProductRepository;
import com.techpixe.product.security.UserContext;
import com.techpixe.product.service.ProductService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService
{
	
	private final ProductRepository productRepository;
	private final ProductMapper productMapper;
	private final UserContext userContext;
	
	private void validateAdminAccess() {
	    if (userContext.isUser()) {
	        throw new ForbiddenException("You are not authorized to perform this operation.");
	    }
	}

	@Override
	public void createProduct(CreateProductRequestDto createProductRequestDto)
	{
		 validateAdminAccess();
		
		if (productRepository.existsByProductCode(createProductRequestDto.getProductCode())) 
		{
			throw new ProductAlreadyExistsException("Product already exists");
		}
		
		Product product = productMapper.toEntity(createProductRequestDto);
		
		productRepository.save(product);		
	}

	@Override
	public ProductResponse getProduct(Long id) {
		
		Product product = productRepository.findById(id).orElseThrow(()->new ProductNotFoundException("Product Not Found"));
		return productMapper.toDto(product);
	}

	@Override
	public Page<ProductResponse> getAll(int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size,Sort.by("id").descending());
		Page<Product> result;

	    if (userContext.isAdmin())
	    {
	        result = productRepository.findAll(pageable);
	    }
	    else 
	    {
	        result = productRepository.findByActiveTrue(pageable);
	    }
	    return result.map(productMapper::toDto);
		    
		//return result.map(product -> productMapper.toResponse(product));f
	}

	@Override
	public ProductResponse updateProduct(Long id, UpdateProductRequest updateProductRequest) {
		validateAdminAccess();
		
		Product product = productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException("Product is not found"));
		productMapper.updateProduct(updateProductRequest, product);
		Product savedProduct = productRepository.save(product);
		return productMapper.toDto(savedProduct);
	}

	@Override
	public void deleteProduct(Long id) {
		validateAdminAccess();
		Product product = productRepository.findById(id).orElseThrow(()->new ProductNotFoundException("Product Not Found"));
		productRepository.delete(product);
	}

	@Override
	public Page<ProductResponse> searchProducts(String keyword, int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size,Sort.by("id").descending());
		Page<Product> result = productRepository.findByProductNameContainingIgnoreCaseOrBrandContainingIgnoreCaseAndActiveTrue(keyword, keyword, pageable);
		return result.map(productMapper::toDto);
		//return result.map(product -> productMapper.toResponse(product));
	}

	@Override
	public Page<ProductResponse> getProductsByCategory(Category category, int page, int size)
	{
		Pageable pageable = PageRequest.of(page, size,Sort.by("id").descending());
		Page<Product> result;

		if (userContext.isAdmin())
		{	
		    result = productRepository.findByCategory(category, pageable);
		}
		else 
		{
		    result = productRepository.findByCategoryAndActiveTrue(category, pageable);
		}

		return result.map(productMapper::toDto);
		//return result.map(product -> productMapper.toResponse(product));
	}

	@Override
	public ProductResponse getProductByCode(String productCode) {
		Product product = productRepository.findByProductCode(productCode).orElseThrow(()->new ProductNotFoundException("Product Not Found"));
		return productMapper.toDto(product);
	}

	@Transactional
	@Override
	public void reduceStock(ReduceStockRequestDto reduceStockRequestDto) {

	    Product product = productRepository.findByProductCode(reduceStockRequestDto.getProductCode())
	            .orElseThrow(() ->new ProductNotFoundException("Product not found with code : " + reduceStockRequestDto.getProductCode()));

	    if (!product.getActive()) {
	        throw new ProductInactiveException("Product is inactive : " + reduceStockRequestDto.getProductCode());
	    }

	    if (product.getAvailableQuantity() < reduceStockRequestDto.getQuantity()) {
	        throw new InsufficientStockException("Insufficient stock for product : " + reduceStockRequestDto.getProductCode());
	    }

	    product.setAvailableQuantity(product.getAvailableQuantity() - reduceStockRequestDto.getQuantity());

	    productRepository.save(product);
	}

}
