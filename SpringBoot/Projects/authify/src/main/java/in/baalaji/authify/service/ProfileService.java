package in.baalaji.authify.service;

import in.baalaji.authify.io.ProfileRequest;
import in.baalaji.authify.io.ProfileResponse;

//Defines what operations your service provides.
public interface ProfileService {
    //Accept Request as parameter and return Response::
    ProfileResponse createProfile(ProfileRequest request);
}
