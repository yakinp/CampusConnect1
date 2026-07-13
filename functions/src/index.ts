import { setGlobalOptions } from "firebase-functions/v2";
import { onCall } from "firebase-functions/v2/https";

import * as admin from "firebase-admin";

admin.initializeApp();

setGlobalOptions({
  maxInstances: 10,
});

export const testFunction = onCall(async (request) => {

  return {
    success: true,
    message: "CampusConnect Cloud Functions are working!",
    timestamp: new Date().toISOString()
  };

});