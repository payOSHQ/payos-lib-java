package vn.payos.model.v2.paymentRequests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("PaymentLinkItem Tests")
public class PaymentLinkItemTest {

  @Test
  @DisplayName("should serialize and deserialize itemCode and taxPercentage")
  void testOptionalFieldsJson() throws Exception {
    ObjectMapper mapper = new ObjectMapper();
    PaymentLinkItem item =
        PaymentLinkItem.builder()
            .name("a")
            .quantity(1)
            .price(1000L)
            .taxPercentage(TaxPercentage.EIGHT)
            .itemCode("SP-001")
            .build();

    JsonNode json = mapper.valueToTree(item);

    assertEquals("SP-001", json.get("itemCode").asText());
    assertEquals(8, json.get("taxPercentage").asInt());
    assertEquals(item, mapper.treeToValue(json, PaymentLinkItem.class));
  }

  @Test
  @DisplayName("should keep the constructor without itemCode")
  void testConstructorWithoutItemCode() {
    PaymentLinkItem item = new PaymentLinkItem("a", 1, 1000L, "piece", TaxPercentage.TEN);

    assertEquals(TaxPercentage.TEN, item.getTaxPercentage());
    assertNull(item.getItemCode());
  }
}
