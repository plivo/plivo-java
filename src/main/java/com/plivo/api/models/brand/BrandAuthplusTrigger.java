package com.plivo.api.models.brand;

import com.plivo.api.models.base.Updater;
import retrofit2.Call;

public class BrandAuthplusTrigger extends Updater<BrandAuthplusResponse> {
  private String businessContactEmail;

  BrandAuthplusTrigger(String id) {
    super(id);
  }

  public String businessContactEmail() {
    return this.businessContactEmail;
  }

  /**
   * @param businessContactEmail The email that gets the PIN. If not set, the one on the brand's
   *                             profile is used.
   */
  public BrandAuthplusTrigger businessContactEmail(final String businessContactEmail) {
    this.businessContactEmail = businessContactEmail;
    return this;
  }

  @Override
  protected Call<BrandAuthplusResponse> obtainCall() {
    return client().getApiService().brandAuthplusTrigger(client().getAuthId(), id, this);
  }
}
