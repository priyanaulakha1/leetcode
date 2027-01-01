nums[i];
            if (count.get(nums[i]) > 1) {
                dup=dup+1;
            }
        }
        if (dup == 0) {
            max = Math.max(sum, max);
        }

        // Sliding window
        for (int i = k; i < n; i++) {

            // Add incoming element
            if (!count.containsKey(nums[i])) {
                count.put(nums[i], 0);
            }

            count.put(nums[i], count.get(nums[i]) + 1);
            if (count.get(nums[i]) > 1) {
                dup=dup+1;
            }
            sum += nums[i];
            // Remove outgoing element
            if (count.get(nums[i-k]) >1) {
                dup--;
            }

            count.put(nums[i-k], count.get(nums[i-k]) - 1);
            sum -= nums[i-k];
            if (dup == 0) {
                max = Math.max(max, sum);
            }
        }

        return max;
    }
}