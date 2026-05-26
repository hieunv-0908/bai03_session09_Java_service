package re.bai03_session09.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import re.bai03_session09.service.InventoryService;

@Controller
@RequestMapping("/api/v1/flash-sale")
@RequiredArgsConstructor
public class FlashSaleController {

    private final InventoryService inventoryService;

    @RequestMapping("/apply-discount")
    public void applyDiscount(@RequestParam("productId") String productId, @RequestParam("qty") int qty) {
        inventoryService.updateStock( productId, qty);

    }
}
