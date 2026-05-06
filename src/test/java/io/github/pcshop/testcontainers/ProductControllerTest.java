package io.github.pcshop.testcontainers;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.pcshop.model.dto.DesktopRequest;
import io.github.pcshop.model.dto.HardDriveRequest;
import io.github.pcshop.model.dto.LaptopRequest;
import io.github.pcshop.model.dto.MonitorRequest;
import io.github.pcshop.model.enums.FormFactor;
import io.github.pcshop.model.enums.ProductType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
public class ProductControllerTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:latest");

    @Autowired
    MockMvc mockMvc;

    ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void createDesktop_thenFindById() throws Exception {
        DesktopRequest request = new DesktopRequest();
        request.setSeries("SN-001");
        request.setManufacturer("Dell");
        request.setPrice(BigDecimal.valueOf(75000));
        request.setStock(5);
        request.setType(ProductType.DESKTOP);
        request.setFormFactor(FormFactor.DESKTOP_TOWER);

        String body = mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.formFactor").value("DESKTOP_TOWER"))
                .andReturn().getResponse().getContentAsString();

        UUID id = UUID.fromString(objectMapper.readTree(body).get("id").asText());

        mockMvc.perform(get("/api/v1/products/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.manufacturer").value("Dell"));
    }

    @Test
    void createLaptop_missingSize_returns422() throws Exception {
        LaptopRequest request = new LaptopRequest();
        request.setSeries("SN-002");
        request.setManufacturer("Lenovo");
        request.setPrice(BigDecimal.valueOf(50000));
        request.setStock(3);
        request.setType(ProductType.LAPTOP);

        mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void findAllByType_returnsOnlyMatchingType() throws Exception {
        MonitorRequest monitor = new MonitorRequest();
        monitor.setSeries("MON-100");
        monitor.setManufacturer("Samsung");
        monitor.setPrice(BigDecimal.valueOf(30000));
        monitor.setStock(10);
        monitor.setType(ProductType.MONITOR);
        monitor.setDiagonal(BigDecimal.valueOf(27.0));

        mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(monitor)))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/v1/products/type/{type}", "MONITOR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].type").value("MONITOR"));
    }

    @Test
    void updateProduct_changesPrice() throws Exception {
        HardDriveRequest request = new HardDriveRequest();
        request.setSeries("HD-001");
        request.setManufacturer("Seagate");
        request.setPrice(BigDecimal.valueOf(5000));
        request.setStock(20);
        request.setType(ProductType.HARD_DRIVE);
        request.setCapacityGb(1000);

        String body = mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        UUID id = UUID.fromString(objectMapper.readTree(body).get("id").asText());

        request.setPrice(BigDecimal.valueOf(4500));
        mockMvc.perform(put("/api/v1/products/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(4500));
    }

    @Test
    void updateProduct_changesCapacity_checkSubclassMapping() throws Exception {
        HardDriveRequest request = new HardDriveRequest();
        request.setSeries("HD-UPDATE-TEST");
        request.setManufacturer("Western Digital");
        request.setPrice(BigDecimal.valueOf(6000));
        request.setStock(10);
        request.setType(ProductType.HARD_DRIVE);
        request.setCapacityGb(500); // Изначально 500 ГБ

        String body = mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        UUID id = UUID.fromString(objectMapper.readTree(body).get("id").asText());

        request.setCapacityGb(2000);

        mockMvc.perform(put("/api/v1/products/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.capacityGb").value(2000));
    }


    @Test
    void getUnknownId_returns404() throws Exception {
        UUID id = UUID.randomUUID();
        mockMvc.perform(get("/api/v1/products/{id}", id))
                .andExpect(status().isNotFound());
    }
}
