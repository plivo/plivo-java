package com.plivo.api;

import com.plivo.api.exceptions.PlivoRestException;
import com.plivo.api.models.brand.*;
import com.plivo.api.models.base.*;
import com.squareup.okhttp.mockwebserver.MockResponse;
import org.junit.Before;
import org.junit.Test;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static junit.framework.TestCase.assertEquals;
import static junit.framework.TestCase.assertNull;
import static junit.framework.TestCase.assertTrue;
import static junit.framework.TestCase.fail;

public class BrandTest extends BaseTest {
    private PlivoClient client;
    @Before
    public void setUp() throws Exception {
        super.setUp();
        client = new PlivoClient("MA123456789012345678",
        "Zmxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
    }

    @Test
    public void brandCreateShouldSucceed() throws Exception {
        String fixtureName = "brandCreateResponse.json";

        expectResponse(fixtureName, 202);
        BrandCreateResponse response = Brand.creator("brand create", "42946d40-33de-4b7d-8421-45e3acc63eed", "STARTER", false, null, null).create();

        assertRequest("POST", "10dlc/Brand/");
    }

    @Test
    public void brandGetShouldSucceed() throws Exception {
        String fixtureName = "brandGetResponse.json";

        expectResponse(fixtureName, 202);
        String brandID = "BOZ5T2X";
        Brand response = Brand.getter(brandID).get();

        assertRequest("GET", "10dlc/Brand/%s/", brandID);
        assertEquals(brandID, response.getBrand().getBrandID());
    }

    @Test
    public void brandListShouldSucceed() throws Exception {
        String fixtureName = "brandListResponse.json";

        expectResponse(fixtureName, 202);
        ListResponse<Brand> response = Brand.lister().limit(2).offset(0).list();

        assertRequest("GET", "10dlc/Brand/");
    }

    @Test
    public void brandUsecaseShouldSucceed() throws Exception {
        String fixtureName = "brandUsecaseGetResponse.json";
        String code = "ACCOUNT_NOTIFICATION";

        expectResponse(fixtureName, 202);
        String brandID = "BFJXXXX";
        BrandUsecase response = Brand.get_usecases(brandID).get();

        assertRequest("GET", "10dlc/Brand/BFJXXXX/usecases/");
        assertEquals(code, response.getUseCases().get(0).getCode());
    }

    @Test
    public void brandDeleteShouldSucceed() throws Exception {
        String fixtureName = "brandDeleteResponse.json";
        String brandID = "BXXX";

        expectResponse(fixtureName, 202);
        BrandDeleteResponse response = Brand.deleter(brandID).delete();

        assertRequest("DELETE", "10dlc/Brand/BXXX/");
        assertEquals("Brand Deactivated", response.getMessage());
        assertEquals("BXXX", response.getBrandId());
    }

    @Test
    public void brandAuthplusTriggerShouldSucceed() throws Exception {
        expectResponse("brandAuthplusTriggerResponse.json", 200);
        BrandAuthplusResponse response = Brand.authplusTrigger("BRPXS6E").businessContactEmail("jane.doe@example.com").update();

        assertRequestWithPayload("POST", "10dlc/Brand/BRPXS6E/authplus/",
            Collections.singletonMap("business_contact_email", "jane.doe@example.com"));
        assertEquals("INITIATED", response.getAuthplusStatus());
        assertEquals("Auth+ verification started.", response.getMessage());
    }

    @Test
    public void brandAuthplusTriggerShouldUseProfileEmailWhenNotSet() throws Exception {
        expectResponse("brandAuthplusTriggerResponse.json", 200);
        Brand.authplusTrigger("BRPXS6E").update();

        assertRequestWithPayload("POST", "10dlc/Brand/BRPXS6E/authplus/", Collections.emptyMap());
    }

    @Test
    public void brandAuthplusResendShouldSucceed() throws Exception {
        expectResponse("brandAuthplusResendResponse.json", 200);
        BaseResponse response = Brand.authplusResender("BRPXS6E").update();

        assertRequest("POST", "10dlc/Brand/BRPXS6E/authplus/resend/");
        assertEquals("Verification email sent.", response.getMessage());
    }

    @Test
    public void brandGetShouldReturnAuthplusFields() throws Exception {
        expectResponse("brandGetResponse.json", 200);
        BrandResponse brand = Brand.getter("BRPXS6E").get().getBrand();

        assertEquals("COMPLETED", brand.getAuthplusStatus());
        assertEquals("jane.doe@example.com", brand.getBusinessContactEmail());
    }

    @Test
    public void brandListShouldFilterByAuthplusStatus() throws Exception {
        expectResponse("brandListResponse.json", 200);
        Brand.lister().authplusStatus("REQUIRED,FAILED").list();

        assertRequest("GET", "10dlc/Brand/", Collections.singletonMap("authplus_status", "REQUIRED,FAILED"));
    }

    @Test
    public void brandListShouldReturnAuthplusFields() throws Exception {
        expectResponse("brandListResponse.json", 200);
        List<Brand> brands = Brand.lister().list().getBrands();

        assertEquals("COMPLETED", brands.get(0).getAuthplusStatus());
        assertEquals("jane.doe@example.com", brands.get(0).getBusinessContactEmail());
        assertNull(brands.get(1).getAuthplusStatus());
        assertNull(brands.get(1).getBusinessContactEmail());
    }

    @Test
    public void brandAuthplusTriggerShouldShowErrorWhenRefused() throws Exception {
        server.enqueue(new MockResponse().setResponseCode(409)
            .setBody("{\"api_id\": \"e1474046-0723-11ed-ab02-0242ac110004\", \"error\": \"Auth+ is already completed for this brand.\"}"));

        try {
            Brand.authplusTrigger("BRPXS6E").update();
            fail("expected PlivoRestException");
        } catch (PlivoRestException e) {
            assertTrue(e.getMessage().contains("Auth+ is already completed for this brand."));
        }
    }
}
