package com.westminster.class_practice.demo.config;


package uk.ac.westminster.productapi.config;

import com.westminster.class_practice.demo.productapi.DatabaseProductRepository;
import com.westminster.class_practice.demo.productapi.InMemoryProductRepository;
import com.westminster.class_practice.demo.productapi.ProductRepository;
import uk.ac.westminster.productapi.DatabaseProductRepository;
import uk.ac.westminster.productapi.InMemoryProductRepository;
import uk.ac.westminster.productapi.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;