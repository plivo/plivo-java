package com.plivo.api.models.brand;

import com.plivo.api.models.base.BaseResponse;
import com.plivo.api.models.base.Updater;
import retrofit2.Call;

public class BrandAuthplusResender extends Updater<BaseResponse> {

  BrandAuthplusResender(String id) {
    super(id);
  }

  @Override
  protected Call<BaseResponse> obtainCall() {
    return client().getApiService().brandAuthplusResend(client().getAuthId(), id);
  }
}
