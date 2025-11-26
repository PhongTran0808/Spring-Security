package vn.iotstar.spring_security.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import vn.iotstar.spring_security.model.Customer;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class CustomerController {

    private final List<Customer> customers = List.of(
            Customer.builder().id("001").name("Nguyễn Hữu Trung").email("trungnht@gmail.com").build(),
            Customer.builder().id("002").name("Hữu Trung").email("trunghu@gmail.com").build(),
            Customer.builder().id("003").name("Thanh Tu").email("thanhtu@gmail.com").build()
    );

    private final Map<String, String> userToCustomerIdMap = Map.of(
            "admin", "001",
            "user", "002",
            "tu", "003"
    );

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("hello Guest");
    }

    @GetMapping("/customer/all")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<Customer>> getCustomerList() {
        return ResponseEntity.ok(this.customers);
    }

    @GetMapping("/customer/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_ADMIN')")
    public ResponseEntity<Customer> getCustomerById(
            @PathVariable("id") String id,
            Authentication authentication
    ) {
        String currentUsername = authentication.getName();

        boolean isAdmin = authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        if (!isAdmin) {
            String allowedCustomerId = userToCustomerIdMap.get(currentUsername);
            if (!id.equals(allowedCustomerId)) {
                return ResponseEntity.status(403).build();
            }
        }

        List<Customer> filteredCustomers = this.customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .collect(Collectors.toList());

        if (!filteredCustomers.isEmpty()) {
            return ResponseEntity.ok(filteredCustomers.get(0));
        }
        return ResponseEntity.notFound().build();
    }
}
