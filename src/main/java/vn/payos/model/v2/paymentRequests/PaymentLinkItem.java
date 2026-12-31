package vn.payos.model.v2.paymentRequests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

/** PaymentLinkItem */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentLinkItem {
  @NonNull
  @JsonProperty("name")
  private String name;

  @NonNull
  @JsonProperty("quantity")
  private Integer quantity;

  @NonNull
  @JsonProperty("price")
  private Long price;

  @JsonProperty("unit")
  private String unit;

  @JsonProperty("taxPercentage")
  private TaxPercentage taxPercentage;

  /** Product code, at most 50 characters. Used for e-invoice integration. */
  @JsonProperty("itemCode")
  private String itemCode;

  /**
   * PaymentLinkItem without an item code
   *
   * @param name product name
   * @param quantity quantity
   * @param price price
   * @param unit unit
   * @param taxPercentage tax percentage
   */
  public PaymentLinkItem(
      @NonNull String name,
      @NonNull Integer quantity,
      @NonNull Long price,
      String unit,
      TaxPercentage taxPercentage) {
    this(name, quantity, price, unit, taxPercentage, null);
  }
}
