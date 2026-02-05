package org.achymake.worldguard.files;

import java.util.ArrayList;
import java.util.HashMap;

public record WorldConfig(boolean Protected, HashMap<String, ArrayList<String>> Whitelisted, HashMap<String, Integer> BreakBlockReverseTimer) {
}
